create table if not exists public.hope_devices (
    user_id text not null,
    device_id uuid not null default gen_random_uuid(),
    display_name text not null check (length(display_name) between 1 and 120),
    platform text not null check (platform in ('ANDROID', 'WINDOWS')),
    permission_scopes text[] not null default '{}'
        check (permission_scopes <@ array[
            'AI_TEXT', 'COMMAND_SEND', 'COMMAND_RECEIVE', 'TASK_SYNC', 'MEMORY_READ'
        ]::text[]),
    token_version integer not null default 1 check (token_version > 0),
    created_at timestamptz not null default now(),
    last_seen_at timestamptz,
    revoked_at timestamptz,
    primary key (device_id),
    unique (user_id, device_id)
);

alter table public.hope_devices enable row level security;
alter table public.hope_devices force row level security;
revoke all on table public.hope_devices from public, anon, authenticated;
grant select, insert, update, delete on table public.hope_devices to service_role;

create index if not exists hope_devices_user_active_idx
    on public.hope_devices (user_id, created_at desc)
    where revoked_at is null;

create table if not exists public.hope_device_pairing_challenges (
    challenge_id uuid primary key default gen_random_uuid(),
    code_hash text not null unique check (code_hash ~ '^[0-9a-f]{64}$'),
    claim_secret_hash text not null unique check (claim_secret_hash ~ '^[0-9a-f]{64}$'),
    display_name text not null check (length(display_name) between 1 and 120),
    platform text not null check (platform in ('WINDOWS')),
    approved_user_id text,
    approved_device_id uuid,
    created_at timestamptz not null default now(),
    expires_at timestamptz not null,
    check (expires_at > created_at),
    check ((approved_user_id is null) = (approved_device_id is null)),
    foreign key (approved_user_id, approved_device_id)
        references public.hope_devices (user_id, device_id)
        on delete cascade
);

alter table public.hope_device_pairing_challenges enable row level security;
alter table public.hope_device_pairing_challenges force row level security;
revoke all on table public.hope_device_pairing_challenges from public, anon, authenticated;
grant select, insert, update, delete on table public.hope_device_pairing_challenges to service_role;

create index if not exists hope_device_pairing_expiry_idx
    on public.hope_device_pairing_challenges (expires_at);

create table if not exists public.hope_device_pairing_limits (
    user_id text primary key,
    window_started_at timestamptz not null default now(),
    attempts integer not null default 0 check (attempts >= 0)
);

alter table public.hope_device_pairing_limits enable row level security;
alter table public.hope_device_pairing_limits force row level security;
revoke all on table public.hope_device_pairing_limits from public, anon, authenticated;
grant select, insert, update, delete on table public.hope_device_pairing_limits to service_role;

create table if not exists public.hope_device_commands (
    user_id text not null,
    command_id uuid not null default gen_random_uuid(),
    source_device_id uuid not null,
    destination_device_id uuid not null,
    idempotency_key uuid not null,
    action jsonb not null check (jsonb_typeof(action) = 'object'),
    status text not null default 'QUEUED'
        check (status in (
            'QUEUED', 'ACKNOWLEDGED', 'RUNNING', 'VERIFIED', 'PERMISSION_REQUIRED',
            'UNSUPPORTED', 'FAILED', 'REJECTED', 'EXPIRED', 'CANCELLED'
        )),
    result jsonb check (result is null or jsonb_typeof(result) = 'object'),
    created_at timestamptz not null default now(),
    expires_at timestamptz not null,
    acknowledged_at timestamptz,
    completed_at timestamptz,
    primary key (user_id, command_id),
    unique (user_id, source_device_id, idempotency_key),
    foreign key (user_id, source_device_id)
        references public.hope_devices (user_id, device_id)
        on delete cascade,
    foreign key (user_id, destination_device_id)
        references public.hope_devices (user_id, device_id)
        on delete cascade,
    check (source_device_id <> destination_device_id),
    check (expires_at > created_at)
);

alter table public.hope_device_commands enable row level security;
alter table public.hope_device_commands force row level security;
revoke all on table public.hope_device_commands from public, anon, authenticated;
grant select, insert, update, delete on table public.hope_device_commands to service_role;

create index if not exists hope_device_commands_inbox_idx
    on public.hope_device_commands (user_id, destination_device_id, created_at)
    where status = 'QUEUED';
create index if not exists hope_device_commands_expiry_idx
    on public.hope_device_commands (expires_at)
    where status in ('QUEUED', 'ACKNOWLEDGED', 'RUNNING');

create table if not exists public.hope_device_audit_events (
    event_id bigint generated always as identity primary key,
    user_id text not null,
    device_id uuid,
    command_id uuid,
    event_type text not null check (event_type ~ '^[a-z][a-z0-9_.-]{0,63}$'),
    details jsonb not null default '{}'::jsonb check (jsonb_typeof(details) = 'object'),
    created_at timestamptz not null default now()
);

alter table public.hope_device_audit_events enable row level security;
alter table public.hope_device_audit_events force row level security;
revoke all on table public.hope_device_audit_events from public, anon, authenticated;
grant select, insert on table public.hope_device_audit_events to service_role;

create index if not exists hope_device_audit_user_created_idx
    on public.hope_device_audit_events (user_id, created_at desc);

create or replace function public.approve_hope_device_pairing(
    requested_code_hash text,
    owner_user_id text,
    granted_scopes text[]
)
returns table (approved_device_id uuid, approved_platform text)
language plpgsql
volatile
security definer
set search_path = ''
as $$
declare
    pairing public.hope_device_pairing_challenges%rowtype;
    attempt_count integer;
    new_device_id uuid;
begin
    if owner_user_id is null or length(owner_user_id) not between 1 and 128 then
        raise exception using errcode = '22023', message = 'owner_invalid';
    end if;
    if granted_scopes is null
       or cardinality(granted_scopes) > 5
       or not (granted_scopes <@ array[
           'AI_TEXT', 'COMMAND_SEND', 'COMMAND_RECEIVE', 'TASK_SYNC', 'MEMORY_READ'
       ]::text[]) then
        raise exception using errcode = '22023', message = 'permission_scopes_invalid';
    end if;

    perform pg_catalog.pg_advisory_xact_lock(
        pg_catalog.hashtextextended('device_pair:' || owner_user_id, 0)
    );

    insert into public.hope_device_pairing_limits (user_id, window_started_at, attempts)
    values (owner_user_id, now(), 1)
    on conflict (user_id) do update
    set window_started_at = case
            when public.hope_device_pairing_limits.window_started_at <= now() - interval '1 minute'
                then now()
            else public.hope_device_pairing_limits.window_started_at
        end,
        attempts = case
            when public.hope_device_pairing_limits.window_started_at <= now() - interval '1 minute'
                then 1
            else public.hope_device_pairing_limits.attempts + 1
        end
    returning attempts into attempt_count;

    if attempt_count > 10 then
        raise exception using errcode = 'P0001', message = 'pairing_rate_limited';
    end if;

    select * into pairing
    from public.hope_device_pairing_challenges as challenges
    where challenges.code_hash = requested_code_hash
      and challenges.platform = 'WINDOWS'
      and challenges.expires_at > now()
      and challenges.approved_device_id is null
    for update;

    if not found then
        raise exception using errcode = 'P0001', message = 'pairing_unavailable';
    end if;

    insert into public.hope_devices (
        user_id, display_name, platform, permission_scopes
    ) values (
        owner_user_id, pairing.display_name, pairing.platform, granted_scopes
    )
    returning device_id into new_device_id;

    update public.hope_device_pairing_challenges
    set approved_user_id = owner_user_id,
        approved_device_id = new_device_id
    where challenge_id = pairing.challenge_id;

    insert into public.hope_device_audit_events (
        user_id, device_id, event_type, details
    ) values (
        owner_user_id, new_device_id, 'device.paired',
        jsonb_build_object('platform', pairing.platform, 'displayName', pairing.display_name)
    );

    return query select new_device_id, pairing.platform;
end;
$$;

revoke all on function public.approve_hope_device_pairing(text, text, text[])
    from public, anon, authenticated;
grant execute on function public.approve_hope_device_pairing(text, text, text[])
    to service_role;

create or replace function public.claim_hope_device_commands(
    owner_user_id text,
    receiver_device_id uuid,
    max_results integer default 10
)
returns table (
    command_id uuid,
    source_device_id uuid,
    action jsonb,
    expires_at timestamptz
)
language sql
volatile
security definer
set search_path = ''
as $$
    update public.hope_devices as devices
    set last_seen_at = now()
    where devices.user_id = owner_user_id
      and devices.device_id = receiver_device_id
      and devices.revoked_at is null;

    update public.hope_device_commands as expired
    set status = 'EXPIRED',
        completed_at = now()
    where expired.user_id = owner_user_id
      and expired.destination_device_id = receiver_device_id
      and expired.status in ('QUEUED', 'ACKNOWLEDGED', 'RUNNING')
      and expired.expires_at <= now();

    with eligible as (
        select commands.user_id, commands.command_id
        from public.hope_device_commands as commands
        join public.hope_devices as destination
          on destination.user_id = commands.user_id
         and destination.device_id = commands.destination_device_id
         and destination.revoked_at is null
        where commands.user_id = owner_user_id
          and commands.destination_device_id = receiver_device_id
          and commands.status = 'QUEUED'
          and commands.expires_at > now()
        order by commands.created_at
        for update of commands skip locked
        limit least(greatest(coalesce(max_results, 10), 1), 20)
    ),
    acknowledged as (
        update public.hope_device_commands as commands
        set status = 'ACKNOWLEDGED',
            acknowledged_at = now()
        from eligible
        where commands.user_id = eligible.user_id
          and commands.command_id = eligible.command_id
        returning commands.command_id, commands.source_device_id,
                  commands.action, commands.expires_at
    )
    select acknowledged.command_id, acknowledged.source_device_id,
           acknowledged.action, acknowledged.expires_at
    from acknowledged;
$$;

revoke all on function public.claim_hope_device_commands(text, uuid, integer)
    from public, anon, authenticated;
grant execute on function public.claim_hope_device_commands(text, uuid, integer)
    to service_role;

create or replace function public.complete_hope_device_command(
    owner_user_id text,
    receiver_device_id uuid,
    target_command_id uuid,
    final_status text,
    final_result jsonb
)
returns boolean
language plpgsql
volatile
security definer
set search_path = ''
as $$
declare
    command public.hope_device_commands%rowtype;
begin
    if final_status not in (
        'VERIFIED', 'PERMISSION_REQUIRED', 'UNSUPPORTED', 'FAILED', 'REJECTED', 'CANCELLED'
    ) then
        raise exception using errcode = '22023', message = 'command_status_invalid';
    end if;
    if final_result is null or jsonb_typeof(final_result) <> 'object' then
        raise exception using errcode = '22023', message = 'command_result_invalid';
    end if;
    if final_status = 'VERIFIED' and (
        coalesce(final_result->>'verified', 'false') <> 'true'
        or coalesce(length(final_result->>'detailCode'), 0) = 0
        or jsonb_typeof(final_result->'completedAtEpochMillis') <> 'number'
        or coalesce(final_result->>'completedAtEpochMillis', '') !~ '^[1-9][0-9]{0,15}$'
    ) then
        raise exception using errcode = '22023', message = 'verification_evidence_missing';
    end if;

    select * into command
    from public.hope_device_commands as commands
    where commands.user_id = owner_user_id
      and commands.command_id = target_command_id
      and commands.destination_device_id = receiver_device_id
    for update;

    if not found then
        raise exception using errcode = 'P0002', message = 'command_not_found';
    end if;
    if command.status not in ('ACKNOWLEDGED', 'RUNNING') then
        raise exception using errcode = 'P0001', message = 'command_not_executable';
    end if;
    if command.expires_at <= now() then
        update public.hope_device_commands
        set status = 'EXPIRED', completed_at = now()
        where user_id = owner_user_id and command_id = target_command_id;
        return false;
    end if;

    update public.hope_device_commands
    set status = final_status,
        result = final_result,
        completed_at = now()
    where user_id = owner_user_id and command_id = target_command_id;

    insert into public.hope_device_audit_events (
        user_id, device_id, command_id, event_type, details
    ) values (
        owner_user_id, receiver_device_id, target_command_id,
        'command.' || lower(final_status),
        jsonb_build_object('detailCode', final_result->>'detailCode')
    );
    return true;
end;
$$;

revoke all on function public.complete_hope_device_command(text, uuid, uuid, text, jsonb)
    from public, anon, authenticated;
grant execute on function public.complete_hope_device_command(text, uuid, uuid, text, jsonb)
    to service_role;

create or replace function public.revoke_hope_device(
    owner_user_id text,
    target_device_id uuid
)
returns boolean
language plpgsql
volatile
security definer
set search_path = ''
as $$
declare
    revoked_device uuid;
begin
    update public.hope_devices as devices
    set revoked_at = now(),
        token_version = devices.token_version + 1
    where devices.user_id = owner_user_id
      and devices.device_id = target_device_id
      and devices.revoked_at is null
    returning devices.device_id into revoked_device;

    if revoked_device is null then
        return false;
    end if;

    update public.hope_device_commands as commands
    set status = 'CANCELLED',
        completed_at = now()
    where commands.user_id = owner_user_id
      and (commands.destination_device_id = target_device_id
        or commands.source_device_id = target_device_id)
      and commands.status in ('QUEUED', 'ACKNOWLEDGED', 'RUNNING');

    insert into public.hope_device_audit_events (
        user_id, device_id, event_type, details
    ) values (
        owner_user_id, target_device_id, 'device.revoked', '{}'::jsonb
    );
    return true;
end;
$$;

revoke all on function public.revoke_hope_device(text, uuid)
    from public, anon, authenticated;
grant execute on function public.revoke_hope_device(text, uuid)
    to service_role;
