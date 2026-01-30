create table spin_cost_configs (
    id BIGSERIAL PRIMARY KEY ,
    cost_points INTEGER not null
                constraint spin_configs_cost_check
                          check ( cost_points > 0 ),
    created_at TIMESTAMPTZ not null default now(),
    created_by UUID
                constraint spin_configs_created_by_fk
                          references users (id),
    reason VARCHAR(512)
)