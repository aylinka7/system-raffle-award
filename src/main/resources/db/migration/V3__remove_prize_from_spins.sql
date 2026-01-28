drop index if exists spins_prize_id_idx;

alter table spins drop column prize_id;

alter table spins drop column if exists status;