-- ==========================================
-- Create Event Type Lookup Table
-- ==========================================

CREATE TABLE public.event_type (
    event_type_id SMALLINT PRIMARY KEY,
    code VARCHAR(50) NOT NULL UNIQUE,
    description VARCHAR(255) NOT NULL
);

-- ==========================================
-- Application Settings
-- ==========================================

CREATE TABLE public.application_settings (
    setting_key VARCHAR(100) PRIMARY KEY,
    setting_value VARCHAR(500) NOT NULL,
    created_date TIMESTAMP NOT NULL DEFAULT NOW(),
    last_updated_date TIMESTAMP NOT NULL DEFAULT NOW()
);

-- ==========================================
-- Seed Initial Application Settings
-- ==========================================

INSERT INTO public.application_settings (
    setting_key,
    setting_value
)
VALUES (
    'LAST_PORTFOLIO_ACTIVITY_VIEWED_DATE',
    NOW()::TEXT
);

-- ==========================================
-- Seed Initial Event Types
-- ==========================================

INSERT INTO public.event_type (
    event_type_id,
    code,
    description
)
VALUES
    (1, 'DIVIDEND_ADDED',   'Dividend event was created'),
    (2, 'DIVIDEND_UPDATED', 'Dividend event was updated'),
    (3, 'DIVIDEND_DELETED', 'Dividend event was deleted');

-- ==========================================
-- Add Event Type To Dividend Events
-- ==========================================

ALTER TABLE public.dividend_events
ADD COLUMN event_type_id SMALLINT NULL;

-- ==========================================
-- Backfill Existing Records
-- ==========================================

UPDATE public.dividend_events
SET event_type_id = 1
WHERE event_type_id IS NULL;

-- ==========================================
-- Enforce NOT NULL Once Data Exists
-- ==========================================

ALTER TABLE public.dividend_events
ALTER COLUMN event_type_id SET NOT NULL;

-- ==========================================
-- Foreign Key Constraint
-- ==========================================

ALTER TABLE public.dividend_events
ADD CONSTRAINT fk_dividend_event_event_type
FOREIGN KEY (event_type_id)
REFERENCES public.event_type(event_type_id);

-- ==========================================
-- Helpful Indexes For Activity Queries
-- ==========================================

CREATE INDEX idx_dividend_events_event_type
ON public.dividend_events(event_type_id);

CREATE INDEX idx_dividend_events_created_date
ON public.dividend_events(created_date DESC);

-- ==========================================
-- Database Release Tracking
-- ==========================================

CREATE TABLE IF NOT EXISTS public.database_release_history (
    release_version VARCHAR(20) PRIMARY KEY,
    applied_date TIMESTAMP NOT NULL DEFAULT NOW()
);

-- ==========================================
-- Record Applied Release
-- ==========================================

INSERT INTO public.database_release_history (
    release_version
)
VALUES (
    '1.4.0'
);