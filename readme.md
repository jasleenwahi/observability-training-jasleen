# Observability Demo

## Project Description

### Item Service

The Item Service is a Spring Boot microservice that simulates item retrieval operations while demonstrating observability practices such as metrics collection and logging.

The service exposes an endpoint that retrieves item information by itemId. To emulate real-world conditions, the service introduces random latency and simulated failures, making it useful for testing monitoring, alerting, and resilience strategies.

#### Key Features

- **Simulated Latency**

Each request introduces a random delay (0–3000 ms) to mimic real network or processing latency.

- **Failure Simulation**

Approximately 30% of requests intentionally fail by throwing a SimulationException, enabling testing of error handling and resilience mechanisms.

- **Metrics with Micrometer**

Request latency is captured using Micrometer Timer metrics (item.latency), allowing integration with monitoring systems like Prometheus and Grafana.

- **Structured Logging**

The service logs request processing, simulated delays, successes, and failures to help with debugging and observability.


## Visual Proof

### Terminal showing structured logs
![](/imgs/terminal.png)

### Grafana Dashboard visualizing your custom Prometheus Counter
![](/imgs/prometheus.png)

### Grafana Explore view querying your JSON structured logs from Loki
![](/imgs/loki.png)

### Grafana Explore view showing a JSON log containing a traceId
![](/imgs/traceid.png)

## tempo showing matching trace open and showing nested span also
![](/imgs/tempo.png)
