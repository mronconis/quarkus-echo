# Quarkus Echo

A minimal [Quarkus](https://quarkus.io/) REST application that echoes back whatever you send it, with [Micrometer](https://micrometer.io/) metrics exposed in Prometheus format.

## Tech Stack

| Component | Version |
|-----------|---------|
| Quarkus | 3.32.4 |
| Java | 17 |
| Micrometer | Prometheus registry |
| Base image | Red Hat UBI 8 + OpenJDK 17 |

## API

| Method | Endpoint | Description |
|--------|----------|-------------|
| `GET` | `/echo?message=hello` | Returns the value of `message` |
| `GET` | `/q/metrics` | Prometheus metrics |
| `GET` | `/q/health` | Health check *(requires `quarkus-smallrye-health`)* |

### Example

```bash
curl "http://localhost:8080/echo?message=hello+world"
# hello world
```

## Tested on

- Apple M4 Pro (macOS, aarch64)

## Prerequisites

- JDK 17+
- Maven 3.9+
- Docker or Podman (for container builds)

## Development

Run in dev mode with live reload:

```bash
mvn quarkus:dev
```

The Dev UI is available at http://localhost:8080/q/dev.

## Build

### JAR

```bash
mvn package
java -jar target/quarkus-app/quarkus-run.jar
```

### Container image

A pre-built image is available on Quay.io:

```bash
podman pull quay.io/mronconi/quarkus-echo:latest
podman run -p 8080:8080 quay.io/mronconi/quarkus-echo:latest
```

To build it yourself, the Dockerfile uses a multi-stage build with official Red Hat UBI images:

| Stage | Image | Purpose |
|-------|-------|---------|
| builder | `ubi8/openjdk-17:1.20` | Compile with Maven + JDK 17 |
| runtime | `ubi8/openjdk-17-runtime:1.20` | Minimal JRE-only image |

```bash
podman build --platform linux/amd64 -f src/main/docker/Dockerfile -t quarkus-echo .
```

## Testing

```bash
mvn test
```

## Project Structure

```
quarkus-echo/
├── pom.xml
├── .gitignore
├── .dockerignore
└── src/
    ├── main/
    │   ├── docker/
    │   │   └── Dockerfile
    │   ├── java/com/redhat/demo/
    │   │   └── EchoResource.java
    │   └── resources/
    │       └── application.properties
    └── test/java/com/redhat/demo/
        └── EchoResourceTest.java
```

## License

This project is provided as-is for demo purposes.
