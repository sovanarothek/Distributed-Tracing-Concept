# Distributed Tracing Concept

## What is Distributed Tracing?
Distributed Tracing helps track a request as it travels
across multiple microservices.

It allows developers to:
- Monitor request flow
- Detect slow services
- Debug failures
- Measure latency
- Visualize microservice communication

## Core Concepts
- **Trace ID** → Unique ID for one request journey
- **Span ID** → Represents one operation inside a trace
- **Span** → Unit of work (HTTP call, DB call, etc.)
- **Micrometer Tracing** → Spring Boot tracing library
- **Zipkin** → Distributed tracing visualization tool
- **API Gateway** → Entry point for requests

## Architecture Flow
Client Request
    ↓
API Gateway
    ↓
Order-Service
    ↓
User-Service

All services share:
- Same Trace ID
- Different Span IDs

## Benefits
- Easy debugging
- Performance monitoring
- Request tracking
- Failure analysis
- Observability

## Projects
- `api-gateway/`  → Gateway Service
- `order-service/` → Calls user-service
- `user-service/`  → Provides user data
