create table if not exists public.hope_message_events (
    id uuid primary key default gen_random_uuid(),
    user_id text not null,
    mode text not null check (mode in ('personal', 'business')),
    source text not null check (source in ('notification', 'whatsapp_cloud', 'chat_backup')),
    source_event_id text not null check (length(source_event_id) between 1 and 512),
    sender_id_hash text,
    sender_display_name text,
    received_at timestamptz not null,
    processing_state text not null default 'pending'
        check (processing_state in ('pending', 'processing', 'completed', 'failed')),
    media_state text not null default 'unavailable'
        check (media_state in ('unavailable', 'available', 'processing', 'completed', 'failed')),
    created_at timestamptz not null default now(),
    updated_at timestamptz not null default now(),
    unique (user_id, mode, source, source_event_id),
    unique (user_id, id)
);

create index if not exists hope_message_events_user_received_idx
    on public.hope_message_events (user_id, received_at desc);
create index if not exists hope_message_events_pending_idx
    on public.hope_message_events (user_id, processing_state, created_at)
    where processing_state in ('pending', 'failed');

create table if not exists public.hope_contact_profiles (
    id uuid primary key default gen_random_uuid(),
    user_id text not null,
    platform_package text not null,
    identity_key text not null,
    display_name text not null,
    relationship_category text,
    preferred_language text not null default 'Auto',
    reply_tone text not null default '',
    communication_preferences jsonb not null default '{}'::jsonb,
    context_summary text not null default '',
    confirmed_at timestamptz,
    approval_required boolean not null default true,
    created_at timestamptz not null default now(),
    updated_at timestamptz not null default now(),
    unique (user_id, platform_package, identity_key),
    unique (user_id, id)
);

create table if not exists public.hope_relationship_profiles (
    id uuid primary key default gen_random_uuid(),
    user_id text not null,
    contact_profile_id uuid not null,
    category text not null check (length(category) between 1 and 80),
    user_confirmed boolean not null default false,
    notes_summary text not null default '',
    updated_at timestamptz not null default now(),
    unique (user_id, contact_profile_id),
    foreign key (user_id, contact_profile_id)
        references public.hope_contact_profiles (user_id, id) on delete cascade
);

create table if not exists public.hope_communication_styles (
    id uuid primary key default gen_random_uuid(),
    user_id text not null,
    scope text not null check (scope in ('personal', 'contact', 'business')),
    contact_profile_id uuid,
    language text not null default 'Auto',
    style_summary text not null default '',
    style_features jsonb not null default '{}'::jsonb,
    user_confirmed boolean not null default false,
    created_at timestamptz not null default now(),
    updated_at timestamptz not null default now(),
    check ((scope = 'contact') = (contact_profile_id is not null)),
    foreign key (user_id, contact_profile_id)
        references public.hope_contact_profiles (user_id, id) on delete cascade
);

create table if not exists public.hope_conversation_summaries (
    id uuid primary key default gen_random_uuid(),
    user_id text not null,
    mode text not null check (mode in ('personal', 'business')),
    contact_profile_id uuid,
    summary text not null check (length(summary) <= 12000),
    created_at timestamptz not null default now(),
    expires_at timestamptz,
    foreign key (user_id, contact_profile_id)
        references public.hope_contact_profiles (user_id, id) on delete cascade
);

create index if not exists hope_conversation_summaries_owner_expiry_idx
    on public.hope_conversation_summaries (user_id, expires_at);

create table if not exists public.hope_media_processing (
    id uuid primary key default gen_random_uuid(),
    user_id text not null,
    message_event_id uuid not null,
    media_kind text not null check (media_kind in ('image', 'audio', 'document', 'unknown')),
    mime_type text not null,
    processing_state text not null default 'pending'
        check (processing_state in ('pending', 'processing', 'completed', 'failed', 'unavailable')),
    result_summary text not null default '',
    result_data jsonb not null default '{}'::jsonb,
    error_code text,
    created_at timestamptz not null default now(),
    completed_at timestamptz,
    foreign key (user_id, message_event_id)
        references public.hope_message_events (user_id, id) on delete cascade
);

create index if not exists hope_media_processing_event_idx
    on public.hope_media_processing (user_id, message_event_id, created_at desc);

create table if not exists public.hope_business_profiles (
    id uuid primary key default gen_random_uuid(),
    user_id text not null,
    business_name text not null check (length(business_name) between 1 and 160),
    category text not null default '',
    products jsonb not null default '[]'::jsonb,
    services jsonb not null default '[]'::jsonb,
    communication_personality text not null default '',
    languages text[] not null default array['English']::text[],
    reply_tone text not null default '',
    customer_support_rules jsonb not null default '{}'::jsonb,
    sales_strategy text not null default '',
    lead_qualification_questions jsonb not null default '[]'::jsonb,
    escalation_rules jsonb not null default '{}'::jsonb,
    working_hours jsonb not null default '{}'::jsonb,
    meta_phone_number_id text,
    automation_enabled boolean not null default false,
    automation_paused boolean not null default true,
    data_retention_days integer not null default 30
        check (data_retention_days between 1 and 365),
    created_at timestamptz not null default now(),
    updated_at timestamptz not null default now(),
    unique (user_id, id)
);

create unique index if not exists hope_business_profiles_meta_phone_idx
    on public.hope_business_profiles (meta_phone_number_id)
    where meta_phone_number_id is not null;

create table if not exists public.hope_business_prompts (
    id uuid primary key default gen_random_uuid(),
    user_id text not null,
    business_profile_id uuid not null,
    prompt_version integer not null check (prompt_version > 0),
    system_prompt text not null check (length(system_prompt) between 1 and 12000),
    is_active boolean not null default false,
    created_at timestamptz not null default now(),
    unique (user_id, business_profile_id, prompt_version),
    foreign key (user_id, business_profile_id)
        references public.hope_business_profiles (user_id, id) on delete cascade
);

create table if not exists public.hope_business_documents (
    id uuid primary key default gen_random_uuid(),
    user_id text not null,
    business_profile_id uuid not null,
    file_name text not null check (length(file_name) between 1 and 255),
    mime_type text not null,
    storage_path text not null,
    content_sha256 text not null check (content_sha256 ~ '^[0-9a-f]{64}$'),
    processing_state text not null default 'pending'
        check (processing_state in ('pending', 'processing', 'completed', 'failed')),
    uploaded_at timestamptz not null default now(),
    deleted_at timestamptz,
    unique (user_id, id),
    foreign key (user_id, business_profile_id)
        references public.hope_business_profiles (user_id, id) on delete cascade
);

create table if not exists public.hope_business_knowledge (
    id uuid primary key default gen_random_uuid(),
    user_id text not null,
    business_profile_id uuid not null,
    source_document_id uuid,
    chunk_index integer not null check (chunk_index >= 0),
    content text not null check (length(content) between 1 and 12000),
    embedding jsonb,
    created_at timestamptz not null default now(),
    unique (user_id, business_profile_id, source_document_id, chunk_index),
    foreign key (user_id, business_profile_id)
        references public.hope_business_profiles (user_id, id) on delete cascade,
    foreign key (user_id, source_document_id)
        references public.hope_business_documents (user_id, id) on delete cascade
);

create index if not exists hope_business_knowledge_search_idx
    on public.hope_business_knowledge using gin (to_tsvector('simple', content));

create table if not exists public.hope_business_messages (
    id uuid primary key default gen_random_uuid(),
    user_id text not null,
    business_profile_id uuid not null,
    provider_message_id text not null,
    sender_business_scoped_id text not null,
    message_type text not null,
    message_text text,
    provider_status text not null default 'received'
        check (provider_status in ('received', 'queued', 'sent', 'delivered', 'read', 'failed', 'handed_over')),
    handover_reason text,
    received_at timestamptz not null,
    expires_at timestamptz not null default (now() + interval '30 days'),
    created_at timestamptz not null default now(),
    updated_at timestamptz not null default now(),
    unique (user_id, business_profile_id, provider_message_id),
    unique (user_id, business_profile_id, id),
    foreign key (user_id, business_profile_id)
        references public.hope_business_profiles (user_id, id) on delete cascade
);

create index if not exists hope_business_messages_retention_idx
    on public.hope_business_messages (expires_at);
create index if not exists hope_business_messages_conversation_idx
    on public.hope_business_messages (user_id, business_profile_id, sender_business_scoped_id, received_at desc);

create table if not exists public.hope_reply_drafts (
    id uuid primary key default gen_random_uuid(),
    user_id text not null,
    mode text not null check (mode in ('personal', 'business')),
    message_event_id uuid,
    contact_profile_id uuid,
    business_profile_id uuid,
    business_message_id uuid,
    draft_text text not null check (length(draft_text) between 1 and 4000),
    draft_state text not null default 'draft'
        check (draft_state in ('draft', 'approved', 'sending', 'sent', 'rejected', 'failed')),
    approval_required boolean not null default true,
    generated_at timestamptz not null default now(),
    approved_at timestamptz,
    sent_at timestamptz,
    check (
        (mode = 'personal' and business_profile_id is null and business_message_id is null) or
        (mode = 'business' and contact_profile_id is null and business_profile_id is not null
            and business_message_id is not null and approval_required)
    ),
    foreign key (user_id, message_event_id)
        references public.hope_message_events (user_id, id) on delete cascade,
    foreign key (user_id, contact_profile_id)
        references public.hope_contact_profiles (user_id, id) on delete cascade,
    foreign key (user_id, business_profile_id)
        references public.hope_business_profiles (user_id, id) on delete cascade,
    foreign key (user_id, business_profile_id, business_message_id)
        references public.hope_business_messages (user_id, business_profile_id, id) on delete cascade
);

create table if not exists public.hope_reply_permissions (
    id uuid primary key default gen_random_uuid(),
    user_id text not null,
    mode text not null check (mode in ('personal', 'business')),
    platform_package text,
    contact_profile_id uuid,
    business_profile_id uuid,
    suggestions_enabled boolean not null default true,
    automatic_replies_enabled boolean not null default false,
    approval_required boolean not null default true,
    updated_at timestamptz not null default now(),
    check (
        (mode = 'personal' and business_profile_id is null) or
        (mode = 'business' and contact_profile_id is null)
    ),
    foreign key (user_id, contact_profile_id)
        references public.hope_contact_profiles (user_id, id) on delete cascade,
    foreign key (user_id, business_profile_id)
        references public.hope_business_profiles (user_id, id) on delete cascade
);

create table if not exists public.hope_processing_logs (
    id uuid primary key default gen_random_uuid(),
    user_id text not null,
    mode text not null check (mode in ('personal', 'business')),
    message_event_id uuid,
    operation text not null check (length(operation) between 1 and 100),
    outcome text not null check (outcome in ('started', 'completed', 'retrying', 'failed', 'cancelled')),
    error_code text,
    details jsonb not null default '{}'::jsonb,
    created_at timestamptz not null default now(),
    foreign key (user_id, message_event_id)
        references public.hope_message_events (user_id, id) on delete cascade
);

create index if not exists hope_processing_logs_user_created_idx
    on public.hope_processing_logs (user_id, created_at desc);

do $$
declare
    table_name text;
    table_names text[] := array[
        'hope_message_events',
        'hope_contact_profiles',
        'hope_relationship_profiles',
        'hope_communication_styles',
        'hope_conversation_summaries',
        'hope_media_processing',
        'hope_business_profiles',
        'hope_business_prompts',
        'hope_business_documents',
        'hope_business_knowledge',
        'hope_business_messages',
        'hope_reply_drafts',
        'hope_reply_permissions',
        'hope_processing_logs'
    ];
begin
    foreach table_name in array table_names loop
        execute format('alter table public.%I enable row level security', table_name);
        execute format('alter table public.%I force row level security', table_name);
        execute format('revoke all on table public.%I from anon', table_name);
        execute format('grant select, insert, update, delete on table public.%I to authenticated', table_name);
        execute format('drop policy if exists owner_all on public.%I', table_name);
        execute format(
            'create policy owner_all on public.%I for all to authenticated using (user_id = (select auth.jwt() ->> ''sub'')) with check (user_id = (select auth.jwt() ->> ''sub''))',
            table_name
        );
    end loop;
end;
$$;

insert into storage.buckets (id, name, public, file_size_limit, allowed_mime_types)
values (
    'hope-business-documents',
    'hope-business-documents',
    false,
    20971520,
    array[
        'application/pdf',
        'text/plain',
        'application/vnd.openxmlformats-officedocument.wordprocessingml.document'
    ]
)
on conflict (id) do update
set public = false,
    file_size_limit = excluded.file_size_limit,
    allowed_mime_types = excluded.allowed_mime_types;

drop policy if exists hope_business_documents_select_owner on storage.objects;
create policy hope_business_documents_select_owner
    on storage.objects for select to authenticated
    using (
        bucket_id = 'hope-business-documents'
        and (storage.foldername(name))[1] = (select auth.jwt() ->> 'sub')
    );

drop policy if exists hope_business_documents_insert_owner on storage.objects;
create policy hope_business_documents_insert_owner
    on storage.objects for insert to authenticated
    with check (
        bucket_id = 'hope-business-documents'
        and (storage.foldername(name))[1] = (select auth.jwt() ->> 'sub')
    );

drop policy if exists hope_business_documents_delete_owner on storage.objects;
create policy hope_business_documents_delete_owner
    on storage.objects for delete to authenticated
    using (
        bucket_id = 'hope-business-documents'
        and (storage.foldername(name))[1] = (select auth.jwt() ->> 'sub')
    );
