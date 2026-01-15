This document explains the logging mechanism implemented in the Customer Service Spring Boot application.
The purpose of this logging setup is to ensure traceability, debuggability, and operational visibility of the application across different layers such as controller and service.

**The logging system is designed to achieve the following:**

* Track application flow across layers

* Capture important business events
* Log errors with sufficient context for debugging

* Maintain logs in files for future analysis

* Avoid noisy or unnecessary logs in production

**The application uses the following logging stack:**

* SLF4J – Logging abstraction

* Logback – Logging framework (default in Spring Boot)

* Spring Boot Logging System

* MDC (Mapped Diagnostic Context) – for correlation ID (request tracing)

**Log levels are used intentionally to control verbosity and performance:**

| Log Level | Usage                                         |
| ---- | --------------------------------------------- |
| INFO | High-level business flow and important events |
| DEBUG | Development-time troubleshooting              |
| WARN | Non-critical issues                           |
| ERROR | Failures and exceptions                       |

**Logging Configuration**

We can find our logging configuration under

src/main/resources/logback-spring.xml

**Key Features of Configuration**:


* Centralized logging configuration

* Console logging for development

* File-based logging for persistence

* Daily log rotation

* Log retention for 30 days

**Log Pattern Format**

The following log pattern is used across console and file logs:

%d{yyyy-MM-dd HH:mm:ss} [%thread] %-5level %logger - %msg

**This format provides:**

Timestamp,
Thread name,
Log level,
Class name,
Message

**Log Destinations**

Logs are written to the following location:
logs/app.log

**Log Rotation & Retention**

* Log files are rotated daily

* Older logs are retained for 30 days

* Automatic cleanup prevents disk space issues

**Logging by Application Layers**

**Controller Layer**:

* API entry logs

* Request handling logs

* High-level flow logs

**Service Layer**

* Business logic execution logs

* Success and failure logs

* Exception logs with context

**Exception Logging Strategy**:

This helps in:

* Root cause analysis

* Faster debugging

* Production issue resolution

**Correlation ID (Request Tracing)**

A Correlation ID is generated per request using MDC and attached to logs.

* Trace a single request across layers

* Debug concurrent requests

* Improves observability

* This enables end-to-end request tracking in logs.



