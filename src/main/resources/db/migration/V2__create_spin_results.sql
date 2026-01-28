create table spin_results (
    spin_id uuid primary key references spins on delete cascade,
    prize_id uuid references prizes on delete set null,
    failure_reason varchar(512),
    spin_status varchar(16) not null
)