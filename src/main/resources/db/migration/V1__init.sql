-- =========================
-- PRIZES
-- =========================
create table prizes
(
    id           uuid primary key,
    name         varchar(255) not null,
    description  varchar(1024) not null,
    total_limit  integer not null check (total_limit >= 0),
    issued_count integer not null default 0 check (issued_count >= 0),
    is_active    boolean not null default true,
    created_at   timestamptz not null default now(),
    updated_at   timestamptz not null default now()
);

create index prizes_is_active_idx
    on prizes (is_active);

-- =========================
-- USERS
-- =========================
create table users
(
    id         uuid primary key,
    email      varchar(255) not null unique,
    name       varchar(255) not null,
    is_active  boolean not null default true,
    created_at timestamptz not null default now(),
    updated_at timestamptz not null default now()
);

create index users_email_idx
    on users (email);

-- =========================
-- ROLES & AUTHORITIES
-- =========================
create table roles
(
    id   serial primary key,
    name varchar(50) not null unique
);

create table authorities
(
    id   serial primary key,
    name varchar(50) not null unique
);

-- =========================
-- USER ROLES
-- =========================
create table user_roles
(
    user_id uuid not null references users on delete cascade,
    role_id integer not null references roles on delete cascade,
    primary key (user_id, role_id)
);

-- =========================
-- ROLE AUTHORITIES
-- =========================
create table role_authorities
(
    role_id      integer not null references roles on delete cascade,
    authority_id integer not null references authorities on delete cascade,
    primary key (role_id, authority_id)
);

-- =========================
-- PARTICIPANT DETAILS
-- =========================
create table participant_details
(
    user_id      uuid primary key references users on delete cascade,
    balance      integer not null default 0 check (balance >= 0),
    spins_count  integer not null default 0,
    last_spin_at timestamptz
);

create index participant_details_balance_idx
    on participant_details (balance);

-- =========================
-- PROCESSED EVENTS
-- =========================
create table processed_events
(
    id           uuid primary key,
    user_id      uuid not null references users on delete cascade,
    type         varchar(255) not null,
    points       integer not null,
    status       varchar(64) not null,
    processed_at timestamptz not null,
    canceled_at  timestamptz,
    created_at   timestamptz not null default now()
);

-- =========================
-- SPINS
-- =========================
create table spins
(
    id          uuid primary key,
    user_id     uuid not null references users on delete cascade,
    points_cost integer not null check (points_cost > 0),
    status      varchar(16) not null,
    prize_id    uuid not null references prizes on delete cascade,
    algorithm   varchar(64) not null,
    seed        varchar(255) not null,
    created_at  timestamptz not null default now()
);

create index spins_prize_id_idx
    on spins (prize_id);

-- =========================
-- POINT TRANSACTIONS
-- =========================
create table point_transactions
(
    id             uuid primary key,
    user_id        uuid not null references users on delete cascade,
    type           varchar(64) not null,
    points_delta   integer not null,
    balance_after  integer not null,
    reference_type varchar(64) not null,
    reference_id   uuid not null,
    created_at     timestamptz not null default now(),

    constraint point_transactions_reference_unique
        unique (reference_type, reference_id, type)
);

create index point_transactions_reference_id_idx
    on point_transactions (reference_id);
