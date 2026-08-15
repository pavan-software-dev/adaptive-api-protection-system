# Adaptive API Protection System

A real-time adaptive API protection system built with **Java, Spring Boot, Redis, and React**.

The system monitors incoming API traffic, evaluates threat levels, dynamically selects an appropriate rate-limiting algorithm, and provides a real-time monitoring dashboard for traffic, threats, algorithms, metrics, and security events.

---

## Overview

Traditional rate limiting often relies on a single algorithm regardless of how traffic behaves.

This project explores an adaptive approach where the protection layer can respond to changing traffic conditions by selecting different rate-limiting strategies.

The system combines:

* Traffic monitoring
* Threat detection
* Adaptive algorithm selection
* Multiple rate-limiting strategies
* Redis-backed rate limiting
* Real-time metrics
* Security event monitoring
* Real-time dashboard updates using Server-Sent Events (SSE)

---

## Key Features

### Adaptive Rate Limiting

The protection layer supports multiple rate-limiting strategies:

* Fixed Window
* Sliding Window
* Token Bucket

The system uses the current traffic/threat conditions to select an appropriate algorithm.

### Threat Detection

Incoming traffic is monitored and assigned a threat level:

* `LOW`
* `MEDIUM`
* `HIGH`

The current threat state is reflected in the monitoring dashboard.

### Redis Integration

Redis is used for rate-limiting operations and distributed request state.

The backend includes Redis services for:

* Request counters
* Token bucket operations

### Real-Time Monitoring

The system continuously tracks:

* Total requests
* Allowed requests
* Blocked requests
* Response time
* Current threat level
* Current algorithm
* Last client IP

### Real-Time Dashboard

The React dashboard provides:

* Traffic visualization
* Threat score
* Threat level
* Algorithm timeline
* Request protection statistics
* Threat distribution
* API performance
* System health
* Security events
* Active client information

Dashboard updates are delivered from the backend using **Server-Sent Events (SSE)**.

---

## System Architecture

```text
                    Incoming API Request
                            |
                            v
                 +----------------------+
                 | Request Interceptor  |
                 +----------+-----------+
                            |
                            v
                 +----------------------+
                 | Traffic Monitoring   |
                 +----------+-----------+
                            |
                            v
                 +----------------------+
                 | Threat Detection     |
                 +----------+-----------+
                            |
                            v
                 +----------------------+
                 | Algorithm Selector   |
                 +----------+-----------+
                            |
              +-------------+-------------+
              |             |             |
              v             v             v
        Fixed Window   Sliding Window  Token Bucket
              |             |             |
              +-------------+-------------+
                            |
                            v
                          Redis
                            |
                            v
                     Allow / Block
                            |
                            v
                 Monitoring Core Service
                            |
                            v
                          SSE
                            |
                            v
                   React Dashboard
```

---

## How It Works

### 1. Request arrives

An incoming API request is intercepted by the protection layer.

The system records information such as:

* HTTP method
* Request URI
* Client IP
* Request timing

### 2. Traffic is monitored

The traffic monitoring service tracks request activity for the client.

### 3. Threat level is evaluated

The threat detection service evaluates the observed traffic and produces a threat level.

```text
LOW
MEDIUM
HIGH
```

### 4. Rate-limiting algorithm is selected

The `AlgorithmSelector` chooses the rate-limiting strategy based on the current protection conditions.

Available strategies:

```text
Fixed Window
Sliding Window
Token Bucket
```

### 5. Request is evaluated

The selected rate limiter determines whether the request should be allowed or blocked.

A blocked request receives:

```text
HTTP 429 Too Many Requests
```

### 6. Monitoring data is updated

The monitoring layer records:

* Request counts
* Allowed requests
* Blocked requests
* Threat changes
* Algorithm changes
* Response times
* Security events

### 7. Dashboard receives live updates

The backend publishes dashboard state through **Server-Sent Events (SSE)**.

The React frontend consumes these updates and refreshes the dashboard in real time.

---

## Technology Stack

### Backend

* Java
* Spring Boot
* Spring Web
* Servlet Filters
* Server-Sent Events (SSE)
* Redis

### Frontend

* React
* Material UI (MUI)
* Recharts
* JavaScript

### Development Tools

* Maven
* Git
* GitHub
* Postman

---

## Rate-Limiting Algorithms

### Fixed Window

Counts requests within a fixed time window.

```text
|--------- Window ---------|
  Requests:  R R R R R
```

### Sliding Window

Tracks request activity across a moving time window.

```text
       |---------|
          Window
        moves with
         traffic
```

### Token Bucket

Uses tokens to control request flow while allowing controlled bursts.

```text
        Token Bucket
       +-------------+
       | ● ● ● ● ●   |
       |             |
       +------+------+
              |
              v
          API Request
```

The adaptive layer determines which strategy should be used based on the observed protection conditions.

---

## Real-Time Dashboard

The dashboard provides a real-time visual representation of the adaptive API protection system, including traffic, protection decisions, threat conditions, algorithm behavior, performance metrics, and security events.

### Dashboard Overview

The dashboard is captured across multiple views to show the complete monitoring interface.

![Adaptive API Protection Dashboard](screenshots/Dashboard.png)

![Adaptive API Protection Dashboard - View 2](screenshots/D2.png)

![Adaptive API Protection Dashboard - View 3](screenshots/D3.png)

![Adaptive API Protection Dashboard - View 4](screenshots/D4.png)

### Metrics

The metrics view provides visibility into request traffic, protection statistics, and API performance.

![Real-Time Metrics](screenshots/Metrics.png)

### Threat Monitoring

The threat monitoring view displays the current threat state and related protection information.

![Threat Monitoring](screenshots/ThreatMonitoring.png)

### Algorithm Monitoring

The algorithm monitoring view shows the rate-limiting strategy used by the protection layer and its behavior over time.

![Algorithm Monitoring](screenshots/Algorithm%20Monitoring.png)

### Security Events

The security events view provides visibility into important protection and traffic events.

![Security Events](screenshots/SecurityEvents.png)

---

## Monitoring Components

The backend contains dedicated services for monitoring and system state.

### Dashboard

Responsible for maintaining the current dashboard state.

### Metrics

Tracks request and performance metrics.

### Threat History

Maintains threat-level history.

### Algorithm History

Tracks algorithm changes over time.

### Security Events

Records important protection events such as:

* Requests
* Allowed requests
* Blocked requests
* Threat changes
* Algorithm changes

### Dashboard Stream

Provides real-time dashboard updates through SSE.

---

## Project Structure

```text
adaptive-api-protection-system/
│
├── screenshots/
│   ├── Dashboard.png
│   ├── D2.png
│   ├── D3.png
│   ├── D4.png
│   ├── Metrics.png
│   ├── ThreatMonitoring.png
│   ├── Algorithm Monitoring.png
│   └── SecurityEvents.png
│
├── src/
│   └── main/
│       ├── java/
│       │   └── ...
│       │
│       └── resources/
│           └── application.properties
│
├── frontend/
│   └── ...
│
├── pom.xml
│
└── README.md
```

The backend is organized into components for:

```text
adaptive/
config/
controller/
dashboard/
event/
filter/
limiter/
metrics/
model/
monitor/
service/
stream/
threat/
```

---

## Running the Backend

Clone the repository:

```bash
git clone https://github.com/pavan-software-dev/adaptive-api-protection-system.git
```

Navigate to the project:

```bash
cd adaptive-api-protection-system
```

Make sure Redis is available according to the configuration in `application.properties`.

Then start the Spring Boot application using Maven:

```bash
mvn spring-boot:run
```

---

## Running the Frontend

Navigate to the frontend project directory:

```bash
cd frontend
```

Install dependencies:

```bash
npm install
```

Start the development server:

```bash
npm run dev
```

Open the local frontend URL displayed by Vite in the terminal.

---

## Real-Time Data Flow

The dashboard uses Server-Sent Events to receive backend updates.

```text
Backend
   |
   | dashboard-update
   v
SSE Stream
   |
   v
React EventSource
   |
   v
Dashboard State
   |
   +----> Metrics
   +----> Threat Gauge
   +----> Algorithm Timeline
   +----> Traffic Charts
   +----> Security Events
```

This allows the dashboard to reflect changes without manually refreshing the page.

---

## Example Protection Flow

```text
Incoming Request
       |
       v
Traffic Monitoring
       |
       v
Threat Detection
       |
       v
Threat Level
       |
       v
Algorithm Selection
       |
       v
Rate Limiter
       |
   +---+---+
   |       |
Allow    Block
   |       |
   v       v
API      HTTP 429
```

---

## Current Capabilities

The current implementation demonstrates:

* Adaptive rate-limiting selection
* Multiple rate-limiting algorithms
* Threat-level monitoring
* Redis-backed protection
* Request monitoring
* Real-time metrics
* Real-time dashboard updates
* Algorithm history
* Threat history
* Security event tracking
* API performance monitoring

---

## Future Improvements

Possible future improvements include:

* Authentication and authorization for the dashboard
* Persistent storage for historical analytics
* More advanced threat detection models
* Configurable rate-limiting policies
* More detailed API-level analytics
* Production deployment
* Automated testing expansion
* Distributed deployment improvements

---

## Demo

A short demonstration video showing the adaptive protection system and real-time dashboard will be added here.

```text
Demo: Coming soon
```

---

## Project Status

**Core implementation completed**

The core adaptive protection, monitoring, Redis integration, and real-time dashboard functionality have been implemented.

---

## Author

**Pavan Godavarthi**

MCA | Software Developer

GitHub:

https://github.com/pavan-software-dev

---

## License

This project is developed for learning, experimentation, and portfolio purposes.
