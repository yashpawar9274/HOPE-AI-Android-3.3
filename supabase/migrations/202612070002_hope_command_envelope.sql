drop function if exists public.claim_hope_device_commands(text, uuid, integer);

create function public.claim_hope_device_commands(
    owner_user_id text,
    receiver_device_id uuid,
    max_results integer default 10
)
returns table (
    command_id uuid,
    source_device_id uuid,
    idempotency_key uuid,
    created_at timestamptz,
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
          and (
              commands.status = 'QUEUED'
              or (
                  commands.status = 'ACKNOWLEDGED'
                  and commands.acknowledged_at <= now() - interval '1 minute'
              )
          )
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
                  commands.idempotency_key, commands.created_at,
                  commands.action, commands.expires_at
    )
    select acknowledged.command_id, acknowledged.source_device_id,
           acknowledged.idempotency_key, acknowledged.created_at,
           acknowledged.action, acknowledged.expires_at
    from acknowledged;
$$;

revoke all on function public.claim_hope_device_commands(text, uuid, integer)
    from public, anon, authenticated;
grant execute on function public.claim_hope_device_commands(text, uuid, integer)
    to service_role;
