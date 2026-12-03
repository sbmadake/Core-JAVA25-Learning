# Lesson 19 – Networking & HTTP

## Theory
- **TCP sockets**: `ServerSocket` (server) and `Socket` (client) exchange byte streams. One thread (or virtual thread) per connection is a simple model with Java 21.
- **URI/URL**: `java.net.URI` for parsing; prefer it over `URL`.
- **`java.net.http.HttpClient`** (Java 11+): modern, supports HTTP/2, sync (`send`) and async (`sendAsync`) requests, `HttpRequest`, `HttpResponse.BodyHandlers`.
- **`com.sun.net.httpserver.HttpServer`**: tiny built-in server – handy for learning and tests.
- **JSON**: not in the JDK – use Jackson or Gson. Here we keep to plain text.
- **Security basics**: use HTTPS, set timeouts, validate input, never trust client data.

## Practical
`EchoServerClient.java` – a TCP echo server and client in one file.
`HttpDemo.java` – starts a local HTTP server on a free port and calls it with `HttpClient` (no internet needed).

## Exercises
1. Build a chat server that broadcasts messages to all clients.
2. Add a `/time` endpoint returning the current time and fetch it.
3. Fetch a real public API with `HttpClient` (if you have internet) and print the status code.

## Quiz
1. TCP vs UDP? *(reliable ordered stream vs unreliable datagrams)*
2. Why set a timeout on requests? *(avoid hanging forever)*

## Summary
`Socket` for raw TCP, `HttpClient` for HTTP, add timeouts and handle failures.
