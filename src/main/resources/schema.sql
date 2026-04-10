-- ============================================================
--  Strategic Initiatives Analytics Dashboard — Schema
--  Database: MySQL
-- ============================================================

-- 1. Business Performance Summary
CREATE TABLE IF NOT EXISTS performance_summary (
    id                 BIGINT          AUTO_INCREMENT PRIMARY KEY,
    total_initiatives  INT             NOT NULL,
    on_track_count     INT             NOT NULL,
    at_risk_count      INT             NOT NULL,
    off_track_count    INT             NOT NULL,
    kpi_percentage     INT             NOT NULL CHECK (kpi_percentage BETWEEN 0 AND 100),
    reporting_period   VARCHAR(20)
);

-- 2. Bright Spot highlight card
CREATE TABLE IF NOT EXISTS bright_spot (
    id                      BIGINT          AUTO_INCREMENT PRIMARY KEY,
    title                   VARCHAR(120)    NOT NULL,
    subtitle                VARCHAR(120),
    revenue_momentum_text   VARCHAR(500),
    pipeline_growth_text    VARCHAR(500),
    pipeline_growth_pct     DOUBLE,
    reporting_period        VARCHAR(20)
);

-- 3. Revenue KPIs broken down by region
CREATE TABLE IF NOT EXISTS regional_metric (
    id                  BIGINT          AUTO_INCREMENT PRIMARY KEY,
    region_code         VARCHAR(10)     NOT NULL,
    region_name         VARCHAR(80),
    revenue_delta_pct   DOUBLE,
    actual_revenue_m    DOUBLE,
    target_revenue_m    DOUBLE,
    reporting_period    VARCHAR(20)
);

-- 4. Bookings & Pipeline metrics
CREATE TABLE IF NOT EXISTS bookings_pipeline_metric (
    id                  BIGINT          AUTO_INCREMENT PRIMARY KEY,
    metric_name         VARCHAR(100)    NOT NULL,
    volume_delta_pct    DOUBLE,
    value_delta_pct     DOUBLE,
    current_value_m     DOUBLE,
    reporting_period    VARCHAR(20)
);

-- 5. People KPIs (eNPS, attrition, etc.)
CREATE TABLE IF NOT EXISTS people_kpi (
    id               BIGINT         AUTO_INCREMENT PRIMARY KEY,
    metric_name      VARCHAR(100)   NOT NULL,
    score_delta      INT,
    current_score    INT,
    target_score     INT,
    description      VARCHAR(500),
    reporting_period VARCHAR(20)
);

-- 6. AI-generated performance narrative
CREATE TABLE IF NOT EXISTS ai_summary (
    id               BIGINT          AUTO_INCREMENT PRIMARY KEY,
    summary_text     LONGTEXT        NOT NULL,
    generated_at     TIMESTAMP,
    model_source     VARCHAR(80),
    reporting_period VARCHAR(20)
);

-- 7. Leadership Focus — Immediate Action items
CREATE TABLE IF NOT EXISTS leadership_action (
    id            BIGINT         AUTO_INCREMENT PRIMARY KEY,
    action_text   VARCHAR(500)   NOT NULL,
    priority      VARCHAR(20),
    action_type   VARCHAR(30),
    owner         VARCHAR(120),
    display_order INT
);

-- 8. Risk Drivers table (What's Driving This)
CREATE TABLE IF NOT EXISTS risk_driver (
    id                  BIGINT          AUTO_INCREMENT PRIMARY KEY,
    description         VARCHAR(300)    NOT NULL,
    impact_level        VARCHAR(30)     NOT NULL,
    latest_commentary   LONGTEXT,
    owner               VARCHAR(120),
    reporting_period    VARCHAR(20)
);

-- 9. Strategic Initiative cards
CREATE TABLE IF NOT EXISTS strategic_initiative (
    id               BIGINT          AUTO_INCREMENT PRIMARY KEY,
    title            VARCHAR(200)    NOT NULL,
    description      LONGTEXT,
    target_date      DATE,
    overall_status   VARCHAR(20)     NOT NULL,
    is_esg_compliant BOOLEAN         NOT NULL DEFAULT FALSE,
    is_technology    BOOLEAN         NOT NULL DEFAULT FALSE,
    is_innovation    BOOLEAN         NOT NULL DEFAULT FALSE,
    domain           VARCHAR(100),
    owner            VARCHAR(120),
    completion_pct   INT
);
