Server-Sent Events (SSE) Implementation

This project implements Server-Sent Events (SSE) using Spring Boot to provide real-time, one-way communication from the server to the client over HTTP.

SSE is useful for scenarios such as:

Live status updates

Progress notifications

Real-time monitoring

Long-running task updates

The endpoint returns an SseEmitter with no timeout (0L), allowing a long-lived connection.

When the client connects:

An initial event (status) is sent to indicate that processing has started.

A heartbeat event is sent every 3 seconds to keep the connection alive.

A scheduled executor handles periodic heartbeat events.

When the client disconnects or an error occurs:

The scheduler is stopped

The SSE connection is gracefully closed

<img width="1239" height="398" alt="image" src="https://github.com/user-attachments/assets/5f3857db-9913-44f0-a97d-f08cb6eb0d34" />
