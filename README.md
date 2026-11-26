# NexusAI

NexusAI is an early-stage, local-first AI knowledge and agent orchestration platform under active development. Its goals are to combine reliable backend engineering with retrieval, model orchestration, tool execution, safety checks, and measurable quality and inference cost.

## Foundation milestone

The Java 21 orchestrator is the only executable application. Spring Boot 4.2.0 provides a REST API, validation support, and Actuator health. Maven and the Maven Wrapper handle builds, and Spring Boot Test supplies JUnit 5 and Mockito. Python is a local development prerequisite for future workloads. The foundation runs independently once Maven has cached the build dependencies.

### Current architecture

```mermaid
flowchart LR
    Client["Local HTTP client"] --> App["Java 21 Spring Boot orchestrator"]
    App --> API["Health and platform information"]
    App --> Actuator["Actuator health"]
```

### Proposed architecture (planned)

```mermaid
flowchart LR
    Client["API clients"] --> Orchestrator["Java orchestrator and agent runtime"]
    Orchestrator --> RAG["Python RAG service"]
    RAG --> Qdrant["Qdrant vector database"]
    Orchestrator --> Gateway["Java model gateway"]
    Gateway --> Providers["Local and hosted LLM providers"]
    Orchestrator --> MCP["MCP servers and tools"]
    Orchestrator --> Guardrails["Guardrail service"]
    Evaluation["Evaluation and observability"] -. measures .-> Orchestrator
    Evaluation -. measures .-> RAG
    Evaluation -. measures .-> Gateway
```

Spring AI, FastAPI, Qdrant, MCP SDKs, local and hosted model providers, NumPy, Sentence Transformers, scikit-learn, PyTorch, evaluation frameworks, and monitoring are future integration candidates.

## Repository layout

| Directory | Role |
| --- | --- |
| `ai-orchestrator/` | Runnable Java API and future request, conversation, and agent orchestration |
| `rag-service/` | Planned Python ingestion and retrieval |
| `model-gateway/` | Planned Java provider abstraction, routing, and cost controls |
| `mcp-servers/` | Planned MCP integrations and tools |
| `guardrail-service/` | Planned input, output, and tool safety checks |
| `evaluation/` | Planned retrieval, answer, latency, and cost evaluation |
| `playground/` | Future independent experiments |
| `scripts/` | Local development utilities |
| `docs/` | Architecture, decisions, and development instructions |
| `data/` | Future sample and synthetic datasets |

## Run locally

Use Java 21, Git, and Python 3.11 or a compatible newer stable release. Use the Maven Wrapper or a compatible system Maven. On macOS, see the [development guide](docs/development-guide.md) for Homebrew and shell setup and IntelliJ import.

```sh
cd ai-orchestrator
./mvnw spring-boot:run
```

The server binds to `127.0.0.1:8080` by default. Spring Boot reads `SPRING_APPLICATION_NAME`, `SERVER_PORT`, and `NEXUSAI_VERSION` from the process environment. The default version comes from the Maven project version. [.env.example](.env.example) lists the defaults. Export variables in your shell or set them in an IntelliJ run configuration. Spring Boot requires the variables in the process environment and does not load `.env` automatically.

```sh
SERVER_PORT=8081 ./mvnw spring-boot:run
```

## API

| Endpoint | Successful response |
| --- | --- |
| `GET /api/v1/health` | HTTP 200 with application name, status, and version |
| `GET /api/v1/info` | HTTP 200 with NexusAI name, version, description, and development stage |
| `GET /actuator/health` | HTTP 200 with status `UP` when healthy |

```sh
curl --fail-with-body http://127.0.0.1:8080/api/v1/health
curl --fail-with-body http://127.0.0.1:8080/api/v1/info
curl --fail-with-body http://127.0.0.1:8080/actuator/health
```

## Build and test

From `ai-orchestrator/`:

```sh
./mvnw clean verify
java -jar target/ai-orchestrator-0.1.0.jar
```

The first build needs access to Maven Central. After a successful build, use `./mvnw -o verify` for offline verification or run the packaged JAR directly.

See the [roadmap](ROADMAP.md), [architecture](docs/architecture.md), and [design decisions](docs/design-decisions.md) for the proposed milestones and their rationale.
