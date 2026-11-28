-- Permanently remove shift scheduling and shift handover features.
-- This migration intentionally deletes existing shift and handover records.

drop table if exists public.handover_tasks;
drop table if exists public.handovers;

alter table if exists public.profiles
  drop constraint if exists profiles_current_shift_fk;

alter table if exists public.profiles
  drop column if exists current_shift_id;

alter table if exists public.tasks
  drop column if exists shift_id,
  drop column if exists handover_notes;

drop table if exists public.shifts;
