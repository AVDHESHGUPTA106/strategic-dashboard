-- ============================================================
--  Strategic Initiatives Analytics Dashboard — Seed Data
--  Mirrors the values visible in the dashboard screenshot.
-- ============================================================

-- ── 1. Performance Summary ────────────────────────────────────────────────────
-- Total: 8 initiatives | On Track: 4 | At Risk: 2 | Off Track: 2 | KPI: 68 %
INSERT INTO performance_summary
    (total_initiatives, on_track_count, at_risk_count, off_track_count, kpi_percentage, reporting_period)
VALUES (8, 4, 2, 2, 68, 'Q3 2025');

-- ── 2. Bright Spot ────────────────────────────────────────────────────────────
-- Featured initiative: DATA & AI - PAIGO
INSERT INTO bright_spot
    (title, subtitle, revenue_momentum_text, pipeline_growth_text, pipeline_growth_pct, reporting_period)
VALUES
    ('DATA & AI - PAIGO',
     'Cloud & Data Platform',
     'Strong Q3 revenue momentum driven by enterprise AI adoption across DACH region.',
     'Pipeline growth of 34% YoY fuelled by new PAIGO framework deals and expanded partnerships.',
     34.0,
     'Q3 2025');

-- ── 3. Regional Revenue KPIs ──────────────────────────────────────────────────
-- AT (Austria), DE (Germany), GC (Global Consolidated)
INSERT INTO regional_metric
    (region_code, region_name, revenue_delta_pct, actual_revenue_m, target_revenue_m, reporting_period)
VALUES
    ('AT', 'Austria',              -12.0,  8.8,  10.0, 'Q3 2025'),
    ('DE', 'Germany',              -18.0, 16.4,  20.0, 'Q3 2025'),
    ('GC', 'Global Consolidated',  -8.0,  46.0,  50.0, 'Q3 2025');

-- ── 4. Bookings & Pipeline Metrics ───────────────────────────────────────────
-- Deal volume: -48 % | Pipeline value: -22 %
INSERT INTO bookings_pipeline_metric
    (metric_name, volume_delta_pct, value_delta_pct, current_value_m, reporting_period)
VALUES
    ('Deal Volume',     -48.0, NULL,  24.0, 'Q3 2025'),
    ('Pipeline Value',  NULL,  -22.0, 78.0, 'Q3 2025');

-- ── 5. People KPIs ────────────────────────────────────────────────────────────
-- eNPS score dropped by 23 points
INSERT INTO people_kpi
    (metric_name, score_delta, current_score, target_score, description, reporting_period)
VALUES
    ('eNPS Score',      -23, 12, 35, 'Employee Net Promoter Score fell sharply in Q3 due to restructuring uncertainty.', 'Q3 2025'),
    ('Attrition Rate',   +3,  9,  6, 'Voluntary attrition rose 3 pp above target; key exits in Data & AI practice.', 'Q3 2025');

-- ── 6. AI-Generated Performance Summary ──────────────────────────────────────
INSERT INTO ai_summary
    (summary_text, generated_at, model_source, reporting_period)
VALUES
    ('Q3 2025 performance reflects a mixed picture across the strategic initiatives portfolio. While the DATA & AI pillar (PAIGO) demonstrates strong momentum with 34 % pipeline growth, revenue execution in Austria and Germany remains materially below plan at -12 % and -18 % respectively. Deal volume contraction of 48 % signals a softening in new business creation that leadership must address urgently. People sentiment has deteriorated with eNPS declining 23 points, increasing attrition risk across critical talent pools. Immediate focus is required on conversion KPI remediation, regional revenue recovery strategies, and retention programmes for high-value contributors.',
     STR_TO_DATE('2025-10-01 08:00:00', '%Y-%m-%d %H:%i:%s'),
     'GPT-4o',
     'Q3 2025');

-- ── 7. Leadership Focus — Immediate Actions ───────────────────────────────────
INSERT INTO leadership_action
    (action_text, priority, action_type, owner, display_order)
VALUES
    ('Fix conversion KPIs — pipeline to closed-won ratio is critically low',       'HIGH',   'REVENUE',   'Chief Revenue Officer',       1),
    ('Address regional revenue gaps in AT and DE with targeted sales sprints',     'HIGH',   'REVENUE',   'VP Sales DACH',               2),
    ('Launch emergency retention programme for Data & AI practice leads',          'HIGH',   'PEOPLE',    'Chief People Officer',        3),
    ('Review and restructure AT market go-to-market strategy',                     'HIGH',   'STRATEGY',  'VP Strategy',                 4),
    ('Accelerate PAIGO deal closures to capture pipeline momentum before Q4',      'MEDIUM', 'REVENUE',   'DATA & AI Practice Lead',     5),
    ('Initiate ESG reporting automation — deadline risk on Initiative #7',         'MEDIUM', 'PROCESS',   'ESG Programme Manager',       6),
    ('Establish weekly risk review cadence with initiative owners',                'MEDIUM', 'PROCESS',   'PMO Director',                7);

-- ── 8. Risk Drivers ───────────────────────────────────────────────────────────
INSERT INTO risk_driver
    (description, impact_level, latest_commentary, owner, reporting_period)
VALUES
    ('Revenue targets missed in AT and DE regions for two consecutive quarters',
     'CRITICAL',
     'Root-cause analysis points to pricing misalignment and slow deal cycles. Sales leadership has been briefed; corrective action plan due by Oct 15.',
     'VP Sales DACH',
     'Q3 2025'),

    ('Deal volume contraction of 48 % vs prior quarter signals pipeline health deterioration',
     'CRITICAL',
     'Top-of-funnel activity is down 30 %. Marketing and Sales alignment workshop scheduled for Oct 7 to address qualification criteria.',
     'Chief Revenue Officer',
     'Q3 2025'),

    ('eNPS score dropped 23 points — voluntary attrition increasing in key practice areas',
     'OPERATIONAL',
     'Exit interviews cite lack of career progression and uncertainty post-reorganisation. HR is designing a targeted retention package.',
     'Chief People Officer',
     'Q3 2025'),

    ('ESG reporting initiative at risk of missing regulatory submission deadline (Dec 2025)',
     'OPERATIONAL',
     'Automation tooling procurement delayed by 6 weeks. Manual workaround under review; escalated to CTO for priority resource allocation.',
     'ESG Programme Manager',
     'Q3 2025'),

    ('Cloud migration initiative blocked by legacy data governance approvals',
     'OPERATIONAL',
     'Data governance board review cycle is 8 weeks vs required 3 weeks. CIO fast-track approval requested.',
     'CTO',
     'Q3 2025');

-- ── 9. Strategic Initiatives ──────────────────────────────────────────────────
INSERT INTO strategic_initiative
    (title, description, target_date, overall_status, is_esg_compliant, is_technology, is_innovation, domain, owner, completion_pct)
VALUES
    ('DATA & AI - PAIGO Platform',
     'Deploy the PAIGO AI framework across enterprise clients in the DACH region to accelerate revenue growth and build a scalable data monetisation engine.',
     '2025-12-31',
     'ON_TRACK',
     FALSE, TRUE, TRUE,
     'Cloud & Data',
     'DATA & AI Practice Lead',
     72),

    ('Cloud Infrastructure Modernisation',
     'Migrate on-premise workloads to multi-cloud architecture (AWS + Azure) to reduce OPEX by 30 % and improve system reliability to 99.9 % SLA.',
     '2026-03-31',
     'AT_RISK',
     FALSE, TRUE, FALSE,
     'Technology',
     'CTO',
     45),

    ('ESG Reporting Automation',
     'Build an automated ESG data pipeline to produce regulatory-compliant reports (EU CSRD) without manual intervention, meeting Dec 2025 deadline.',
     '2025-12-15',
     'AT_RISK',
     TRUE, TRUE, FALSE,
     'Sustainability',
     'ESG Programme Manager',
     38),

    ('Digital Customer Experience (DCX) Transformation',
     'Redesign end-to-end customer journeys across digital channels — web, mobile, and partner portal — to increase NPS by 15 points.',
     '2026-06-30',
     'ON_TRACK',
     FALSE, TRUE, TRUE,
     'Customer',
     'Chief Digital Officer',
     58),

    ('Revenue Operations (RevOps) Centralisation',
     'Unify Sales, Marketing, and Customer Success data and tooling under a single RevOps function to improve forecast accuracy and shorten sales cycles.',
     '2025-12-31',
     'OFF_TRACK',
     FALSE, FALSE, FALSE,
     'Revenue',
     'Chief Revenue Officer',
     22),

    ('People & Culture Transformation',
     'Implement leadership development programmes, revised career frameworks, and a real-time employee sentiment platform to recover eNPS to +35.',
     '2026-03-31',
     'AT_RISK',
     FALSE, FALSE, FALSE,
     'People',
     'Chief People Officer',
     30),

    ('AT Market Growth Strategy',
     'Develop and execute a revised go-to-market strategy for Austria including new local partnerships, pricing restructure, and dedicated sales team.',
     '2026-01-31',
     'OFF_TRACK',
     FALSE, FALSE, TRUE,
     'Sales',
     'VP Sales DACH',
     15),

    ('Innovation Lab — Next-Gen Product Incubation',
     'Establish a formal innovation lab to incubate 3 new product concepts per year using design-thinking sprints and external startup partnerships.',
     '2026-06-30',
     'ON_TRACK',
     FALSE, TRUE, TRUE,
     'Innovation',
     'Chief Innovation Officer',
     60);
