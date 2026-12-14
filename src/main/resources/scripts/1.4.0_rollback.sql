-- ==========================================
-- Rollback Portfolio Activity/Event Types
-- ==========================================

DROP INDEX IF EXISTS public.idx_dividend_events_created_date;

DROP INDEX IF EXISTS public.idx_dividend_events_event_type;

ALTER TABLE public.dividend_events
DROP CONSTRAINT IF EXISTS fk_dividend_event_event_type;

ALTER TABLE public.dividend_events
DROP COLUMN IF EXISTS event_type_id;

DROP TABLE IF EXISTS public.application_settings;

DROP TABLE IF EXISTS public.event_type;

delete from database_release_history
where release_version = '1.4.0';
