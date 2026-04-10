# Strategic Dashboard — API Reference & Run Guide

Spring Boot REST API backend for the Strategic Initiatives Analytics Dashboard.
Uses an **H2 in-memory database** seeded automatically from `schema.sql` and `data.sql` on every startup.

---

## Prerequisites

| Tool | Minimum Version |
|------|----------------|
| Java | 17 |
| Maven | 3.8+ |

---

## Running the Application

```bash
# Clone / open the project, then from the project root:
mvn spring-boot:run
```

The server starts on **`http://localhost:8080`**.

To build a runnable JAR instead:

```bash
mvn clean package -DskipTests
java -jar target/strategic-dashboard-1.0.0-SNAPSHOT.jar
```

### H2 Console

Browse the in-memory database at:

```
http://localhost:8080/h2-console
```

| Field | Value |
|-------|-------|
| JDBC URL | `jdbc:h2:mem:dashboarddb` |
| Username | `sa` |
| Password | *(leave blank)* |

---

## Actuator Endpoints

Spring Boot Actuator is enabled and exposes the following management endpoints:

| Endpoint | URL | Description |
|----------|-----|-------------|
| Health | `http://localhost:8080/actuator/health` | App & DB health with full details |
| Info | `http://localhost:8080/actuator/info` | Application name and version |
| Metrics | `http://localhost:8080/actuator/metrics` | JVM, HTTP, and system metrics |
| Environment | `http://localhost:8080/actuator/env` | All resolved configuration properties |
| Beans | `http://localhost:8080/actuator/beans` | All Spring beans registered in the context |

```bash
# Health check (shows DB and disk status)
curl http://localhost:8080/actuator/health

# Application info
curl http://localhost:8080/actuator/info

# All available metrics keys
curl http://localhost:8080/actuator/metrics

# Specific metric (e.g. JVM memory used)
curl "http://localhost:8080/actuator/metrics/jvm.memory.used"

# Environment properties
curl http://localhost:8080/actuator/env

# All registered beans
curl http://localhost:8080/actuator/beans
```

---

## Base URL

```
http://localhost:8080/api/v1
```

All examples below use `curl`. Replace with any HTTP client (Postman, HTTPie, etc.).

---

## 1. Performance Summary `/api/v1/summary`

| Method | Path | Description |
|--------|------|-------------|
| GET | `/api/v1/summary` | All summary records |
| GET | `/api/v1/summary/latest` | Most recent record |
| GET | `/api/v1/summary/{id}` | Record by ID |
| GET | `/api/v1/summary/dashboard` | Full aggregated dashboard snapshot |
| POST | `/api/v1/summary` | Create a new record |
| PUT | `/api/v1/summary/{id}` | Update an existing record |

```bash
# Get all
curl http://localhost:8080/api/v1/summary

# Get latest
curl http://localhost:8080/api/v1/summary/latest

# Get by ID
curl http://localhost:8080/api/v1/summary/1

# Full dashboard snapshot (aggregates all domains)
curl http://localhost:8080/api/v1/summary/dashboard

# Create
curl -X POST http://localhost:8080/api/v1/summary \
  -H "Content-Type: application/json" \
  -d '{
    "totalInitiatives": 10,
    "onTrackCount": 5,
    "atRiskCount": 3,
    "offTrackCount": 2,
    "kpiPercentage": 72,
    "reportingPeriod": "Q4 2025"
  }'

# Update
curl -X PUT http://localhost:8080/api/v1/summary/1 \
  -H "Content-Type: application/json" \
  -d '{
    "totalInitiatives": 10,
    "onTrackCount": 6,
    "atRiskCount": 2,
    "offTrackCount": 2,
    "kpiPercentage": 75,
    "reportingPeriod": "Q3 2025"
  }'
```

---

## 2. Strategic Initiatives `/api/v1/initiatives`

| Method | Path | Description |
|--------|------|-------------|
| GET | `/api/v1/initiatives` | All initiatives |
| GET | `/api/v1/initiatives/{id}` | Initiative by ID |
| GET | `/api/v1/initiatives?status={status}` | Filter by status |
| GET | `/api/v1/initiatives/esg` | ESG-tagged initiatives |
| GET | `/api/v1/initiatives/technology` | Technology-tagged initiatives |
| GET | `/api/v1/initiatives/innovation` | Innovation-tagged initiatives |
| POST | `/api/v1/initiatives` | Create an initiative |
| PUT | `/api/v1/initiatives/{id}` | Update an initiative |
| PATCH | `/api/v1/initiatives/{id}/status?status={status}` | Update status field only |
| DELETE | `/api/v1/initiatives/{id}` | Delete an initiative |

**Accepted `status` values:** `ON_TRACK`, `AT_RISK`, `OFF_TRACK`, `COMPLETED`, `NOT_STARTED`

```bash
# Get all
curl http://localhost:8080/api/v1/initiatives

# Get by ID
curl http://localhost:8080/api/v1/initiatives/1

# Filter by status
curl "http://localhost:8080/api/v1/initiatives?status=AT_RISK"
curl "http://localhost:8080/api/v1/initiatives?status=ON_TRACK"

# ESG / Technology / Innovation subsets
curl http://localhost:8080/api/v1/initiatives/esg
curl http://localhost:8080/api/v1/initiatives/technology
curl http://localhost:8080/api/v1/initiatives/innovation

# Create
curl -X POST http://localhost:8080/api/v1/initiatives \
  -H "Content-Type: application/json" \
  -d '{
    "title": "Cloud Migration",
    "description": "Migrate on-prem workloads to Azure",
    "overallStatus": "ON_TRACK",
    "progressPct": 45,
    "reportingPeriod": "Q4 2025",
    "isEsgCompliant": false,
    "isTechnology": true,
    "isInnovation": false
  }'

# Update
curl -X PUT http://localhost:8080/api/v1/initiatives/1 \
  -H "Content-Type: application/json" \
  -d '{
    "title": "Cloud Migration",
    "description": "Updated description",
    "overallStatus": "AT_RISK",
    "progressPct": 30,
    "reportingPeriod": "Q4 2025",
    "isEsgCompliant": false,
    "isTechnology": true,
    "isInnovation": false
  }'

# Patch status only
curl -X PATCH "http://localhost:8080/api/v1/initiatives/1/status?status=COMPLETED"

# Delete
curl -X DELETE http://localhost:8080/api/v1/initiatives/1
```

---

## 3. Bright Spot `/api/v1/bright-spot`

| Method | Path | Description |
|--------|------|-------------|
| GET | `/api/v1/bright-spot` | All bright-spot records |
| GET | `/api/v1/bright-spot/latest` | Most recent record |
| GET | `/api/v1/bright-spot/{id}` | Record by ID |
| GET | `/api/v1/bright-spot?period={period}` | Filter by reporting period |
| POST | `/api/v1/bright-spot` | Create a record |
| PUT | `/api/v1/bright-spot/{id}` | Update a record |
| DELETE | `/api/v1/bright-spot/{id}` | Delete a record |

```bash
# Get all
curl http://localhost:8080/api/v1/bright-spot

# Get latest
curl http://localhost:8080/api/v1/bright-spot/latest

# Get by ID
curl http://localhost:8080/api/v1/bright-spot/1

# Filter by period
curl "http://localhost:8080/api/v1/bright-spot?period=Q3+2025"

# Create
curl -X POST http://localhost:8080/api/v1/bright-spot \
  -H "Content-Type: application/json" \
  -d '{
    "title": "DATA & AI - PAIGO",
    "subtitle": "Cloud & Data Platform",
    "revenueMomentumText": "Strong Q4 revenue momentum driven by enterprise AI adoption.",
    "pipelineGrowthText": "Pipeline growth of 40% YoY.",
    "pipelineGrowthPct": 40.0,
    "reportingPeriod": "Q4 2025"
  }'

# Update
curl -X PUT http://localhost:8080/api/v1/bright-spot/1 \
  -H "Content-Type: application/json" \
  -d '{
    "title": "DATA & AI - PAIGO",
    "subtitle": "Cloud & Data Platform",
    "revenueMomentumText": "Updated momentum text.",
    "pipelineGrowthText": "Updated pipeline text.",
    "pipelineGrowthPct": 38.0,
    "reportingPeriod": "Q3 2025"
  }'

# Delete
curl -X DELETE http://localhost:8080/api/v1/bright-spot/1
```

---

## 4. Leadership Actions `/api/v1/leadership`

| Method | Path | Description |
|--------|------|-------------|
| GET | `/api/v1/leadership` | All actions (ordered by display position) |
| GET | `/api/v1/leadership/{id}` | Action by ID |
| GET | `/api/v1/leadership?priority={priority}` | Filter by priority |
| POST | `/api/v1/leadership` | Create an action |
| PUT | `/api/v1/leadership/{id}` | Update an action |
| DELETE | `/api/v1/leadership/{id}` | Delete an action |

**Accepted `priority` values:** `HIGH`, `MEDIUM`, `LOW`

```bash
# Get all
curl http://localhost:8080/api/v1/leadership

# Get by ID
curl http://localhost:8080/api/v1/leadership/1

# Filter by priority
curl "http://localhost:8080/api/v1/leadership?priority=HIGH"

# Create
curl -X POST http://localhost:8080/api/v1/leadership \
  -H "Content-Type: application/json" \
  -d '{
    "actionTitle": "Accelerate pipeline recovery in DE region",
    "actionDetail": "Focus on enterprise deals above €500k threshold",
    "priority": "HIGH",
    "displayOrder": 1,
    "reportingPeriod": "Q4 2025"
  }'

# Update
curl -X PUT http://localhost:8080/api/v1/leadership/1 \
  -H "Content-Type: application/json" \
  -d '{
    "actionTitle": "Updated action title",
    "actionDetail": "Updated detail",
    "priority": "MEDIUM",
    "displayOrder": 2,
    "reportingPeriod": "Q3 2025"
  }'

# Delete
curl -X DELETE http://localhost:8080/api/v1/leadership/1
```

---

## 5. Risks & Metrics `/api/v1/risks`

### 5a. Regional Revenue KPIs

| Method | Path | Description |
|--------|------|-------------|
| GET | `/api/v1/risks/regional` | All regional metrics |
| GET | `/api/v1/risks/regional/{regionCode}` | Metrics for a region (e.g. `AT`, `DE`, `GC`) |
| POST | `/api/v1/risks/regional` | Create a regional metric |
| PUT | `/api/v1/risks/regional/{id}` | Update a regional metric |

```bash
# Get all regions
curl http://localhost:8080/api/v1/risks/regional

# Get by region code
curl http://localhost:8080/api/v1/risks/regional/AT
curl http://localhost:8080/api/v1/risks/regional/DE
curl http://localhost:8080/api/v1/risks/regional/GC

# Create
curl -X POST http://localhost:8080/api/v1/risks/regional \
  -H "Content-Type: application/json" \
  -d '{
    "regionCode": "UK",
    "regionName": "United Kingdom",
    "revenueDeltaPct": -5.0,
    "actualRevenueM": 12.5,
    "targetRevenueM": 13.2,
    "reportingPeriod": "Q4 2025"
  }'

# Update
curl -X PUT http://localhost:8080/api/v1/risks/regional/1 \
  -H "Content-Type: application/json" \
  -d '{
    "regionCode": "AT",
    "regionName": "Austria",
    "revenueDeltaPct": -10.0,
    "actualRevenueM": 9.0,
    "targetRevenueM": 10.0,
    "reportingPeriod": "Q3 2025"
  }'
```

### 5b. Bookings & Pipeline

| Method | Path | Description |
|--------|------|-------------|
| GET | `/api/v1/risks/bookings` | All bookings/pipeline metrics |
| GET | `/api/v1/risks/bookings/{id}` | Metric by ID |
| POST | `/api/v1/risks/bookings` | Create a metric |

```bash
# Get all
curl http://localhost:8080/api/v1/risks/bookings

# Get by ID
curl http://localhost:8080/api/v1/risks/bookings/1

# Create
curl -X POST http://localhost:8080/api/v1/risks/bookings \
  -H "Content-Type: application/json" \
  -d '{
    "metricName": "Deal Volume",
    "volumeDeltaPct": -48.0,
    "currentValueM": 24.0,
    "reportingPeriod": "Q4 2025"
  }'
```

### 5c. People KPIs

| Method | Path | Description |
|--------|------|-------------|
| GET | `/api/v1/risks/people` | All People KPI records |
| GET | `/api/v1/risks/people/{id}` | Record by ID |
| POST | `/api/v1/risks/people` | Create a record |

```bash
# Get all
curl http://localhost:8080/api/v1/risks/people

# Get by ID
curl http://localhost:8080/api/v1/risks/people/1

# Create
curl -X POST http://localhost:8080/api/v1/risks/people \
  -H "Content-Type: application/json" \
  -d '{
    "metricName": "eNPS Score",
    "scoreDelta": -23,
    "currentScore": 12,
    "targetScore": 35,
    "description": "eNPS fell due to restructuring uncertainty.",
    "reportingPeriod": "Q4 2025"
  }'
```

### 5d. Risk Snapshot

| Method | Path | Description |
|--------|------|-------------|
| GET | `/api/v1/risks/snapshot` | All risk categories combined in one response |

```bash
curl http://localhost:8080/api/v1/risks/snapshot
```

---

## 6. Risk Drivers `/api/v1/risks/drivers`

| Method | Path | Description |
|--------|------|-------------|
| GET | `/api/v1/risks/drivers` | All risk driver rows |
| GET | `/api/v1/risks/drivers/{id}` | Driver by ID |
| GET | `/api/v1/risks/drivers?impact={level}` | Filter by impact level |
| GET | `/api/v1/risks/drivers?period={period}` | Filter by reporting period |
| POST | `/api/v1/risks/drivers` | Create a driver |
| PUT | `/api/v1/risks/drivers/{id}` | Update a driver |
| DELETE | `/api/v1/risks/drivers/{id}` | Delete a driver |

**Accepted `impact` values:** `CRITICAL`, `OPERATIONAL`, `FINANCIAL`, `REPUTATIONAL`

```bash
# Get all
curl http://localhost:8080/api/v1/risks/drivers

# Get by ID
curl http://localhost:8080/api/v1/risks/drivers/1

# Filter by impact
curl "http://localhost:8080/api/v1/risks/drivers?impact=CRITICAL"
curl "http://localhost:8080/api/v1/risks/drivers?impact=FINANCIAL"

# Filter by period
curl "http://localhost:8080/api/v1/risks/drivers?period=Q3+2025"

# Create
curl -X POST http://localhost:8080/api/v1/risks/drivers \
  -H "Content-Type: application/json" \
  -d '{
    "driverTitle": "Market Compression in DACH",
    "driverDetail": "Competitor pricing pressure reducing deal margins by 15%.",
    "impactLevel": "FINANCIAL",
    "reportingPeriod": "Q4 2025"
  }'

# Update
curl -X PUT http://localhost:8080/api/v1/risks/drivers/1 \
  -H "Content-Type: application/json" \
  -d '{
    "driverTitle": "Updated driver title",
    "driverDetail": "Updated detail.",
    "impactLevel": "CRITICAL",
    "reportingPeriod": "Q3 2025"
  }'

# Delete
curl -X DELETE http://localhost:8080/api/v1/risks/drivers/1
```

---

## 7. AI Summary `/api/v1/ai-summary`

| Method | Path | Description |
|--------|------|-------------|
| GET | `/api/v1/ai-summary` | All AI-generated summaries |
| GET | `/api/v1/ai-summary/latest` | Most recently generated summary |
| GET | `/api/v1/ai-summary/{id}` | Summary by ID |
| GET | `/api/v1/ai-summary?period={period}` | Latest summary for a reporting period |
| POST | `/api/v1/ai-summary` | Store a new generated summary |
| DELETE | `/api/v1/ai-summary/{id}` | Delete a summary |

```bash
# Get all
curl http://localhost:8080/api/v1/ai-summary

# Get latest
curl http://localhost:8080/api/v1/ai-summary/latest

# Get by ID
curl http://localhost:8080/api/v1/ai-summary/1

# Filter by period
curl "http://localhost:8080/api/v1/ai-summary?period=Q3+2025"

# Create
curl -X POST http://localhost:8080/api/v1/ai-summary \
  -H "Content-Type: application/json" \
  -d '{
    "summaryText": "Q4 performance reflects mixed results across regions with strong DATA & AI pipeline growth offsetting revenue shortfalls in DE.",
    "reportingPeriod": "Q4 2025",
    "generatedAt": "2026-01-15T10:00:00"
  }'

# Delete
curl -X DELETE http://localhost:8080/api/v1/ai-summary/1
```

---

## Quick Smoke Test

Run this sequence after startup to verify all primary GET endpoints in one go:

```bash
BASE="http://localhost:8080/api/v1"

curl -s "$BASE/summary/dashboard"      | head -5
curl -s "$BASE/summary/latest"         | head -5
curl -s "$BASE/initiatives"            | head -5
curl -s "$BASE/initiatives/esg"        | head -5
curl -s "$BASE/bright-spot/latest"     | head -5
curl -s "$BASE/leadership"             | head -5
curl -s "$BASE/risks/snapshot"         | head -5
curl -s "$BASE/risks/regional"         | head -5
curl -s "$BASE/risks/bookings"         | head -5
curl -s "$BASE/risks/people"           | head -5
curl -s "$BASE/risks/drivers"          | head -5
curl -s "$BASE/ai-summary/latest"      | head -5
```
