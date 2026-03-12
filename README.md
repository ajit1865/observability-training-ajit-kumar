# Ajit-kumar

# Day 1: Logs & Metrics Foundation

## Project Overview
This service is a simple "Inventory" REST API built with Spring Boot. It exposes a single GET endpoint (`/api/inventory/{itemId}`) that simulates fetching an item's details.

### Error & Latency Scenarios
To generate realistic telemetry data for observability:
- **Delay Simulation**: The service intentionally pauses for a random duration (0 to 1000 ms) before processing each request, simulating variability in database or network response times.
- **Error Simulation**: The service randomly throws a `RuntimeException` with a 20% probability, corresponding to a simulated database connection failure. This results in an HTTP 500 status code response.

Both successful and failed outcomes are measured using a Micrometer `Counter` with a dynamic `status` tag (`status="success"` or `status="error"`). Logs are formatted as structured JSON using `logstash-logback-encoder` and written to a file scraped by Promtail. Promtail, Loki, Prometheus, and Grafana run locally via Docker Compose to aggregate these logs and metrics.

## Visual Proof

### 1. A screenshot of a Grafana Dashboard visualizing your custom Prometheus Counter
<img width="1554" height="889" alt="Screenshot from 2026-03-11 17-57-47" src="https://github.com/user-attachments/assets/d3f7b79a-7e8d-412a-a9f4-1c54053201ae" />


### 2. A screenshot of the Grafana Explore view querying your JSON structured logs from Loki.
<img width="1847" height="960" alt="Screenshot from 2026-03-11 18-12-17" src="https://github.com/user-attachments/assets/15a1ca53-ed7d-471b-a859-9fe0947a9981" />


### 3. A screenshot of your Terminal/Console showing the raw JSON structured logs being outputted. 

<img width="1107" height="346" alt="Screenshot from 2026-03-11 18-25-38" src="https://github.com/user-attachments/assets/ee8360d2-7fb8-445c-aec1-1337f78e597f" />
<img width="1847" height="960" alt="Screenshot from 2026-03-11 18-05-51" src="https://github.com/user-attachments/assets/43520b58-969a-4e14-8955-92c7f3be5ee3" />

