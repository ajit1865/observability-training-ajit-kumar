Ajit-kumar

# Day 1: Logs & Metrics Foundation

## Project Overview
This service is a simple "Inventory" REST API built with Spring Boot. It exposes a single GET endpoint (`/api/inventory/{itemId}`) that simulates fetching an item's details.

### Error & Latency Scenarios
To generate realistic telemetry data for observability:
- **Delay Simulation**: The service intentionally pauses for a random duration (0 to 1000 ms) before processing each request, simulating variability in database or network response times.
- **Error Simulation**: The service randomly throws a `RuntimeException` with a 20% probability, corresponding to a simulated database connection failure. This results in an HTTP 500 status code response.

Both successful and failed outcomes are measured using a Micrometer `Counter` with a dynamic `status` tag (`status="success"` or `status="error"`). Logs are formatted as structured JSON using `logstash-logback-encoder` and written to a file scraped by Promtail. Promtail, Loki, Prometheus, and Grafana run locally via Docker Compose to aggregate these logs and metrics.

## Visual Proof

### 1. Custom Prometheus Counter Visualization
*(Please insert screenshot of Grafana Dashboard visualizing the custom `inventory_requests_total` counter grouped by `status` here)*

### 2. Structured Logs Query in Grafana Explore
*(Please insert screenshot of Grafana Explore querying the structured JSON logs from Loki here)*

### 3. Raw JSON Structured Logs
*(Please insert screenshot of the Terminal/Console outputting the raw JSON structured logs here)*
