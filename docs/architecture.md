# Architecture

## Current implementation

The orchestrator starts an embedded HTTP server on loopback. Spring MVC routes two versioned GET requests to a controller that returns immutable response records. Spring configuration provides the application name, port, and version. Actuator exposes its standard health response. The process has no service dependencies. The Maven project packages an executable JAR and verifies the HTTP endpoints against an application started on an ephemeral loopback port.

## Proposed architecture

| Area | Intended responsibility |
| --- | --- |
| Java orchestrator | Own request and conversation lifecycles, workflows, agent state, cancellation, and task concurrency |
| Python RAG service | Parse, chunk, embed, and index documents, then perform semantic and hybrid retrieval and reranking |
| Java model gateway | Adapt provider APIs, route and batch calls, account for tokens and cost, and handle caching, limits, retries, and fallback |
| MCP servers | Expose filesystem, GitHub, knowledge, and external API tools with discovery and invocation |
| Guardrail service | Validate inputs and outputs, classify content, detect injection and sensitive information, and authorize tool use |
| Evaluation | Measure retrieval quality, answer accuracy, relevance, groundedness, faithfulness, latency, tokens, cost, and regressions |
| Playground | Isolate experiments in tokenization, embeddings, vector math, ML, attention, transformers, fine-tuning, and quantization |
| Scripts, docs, and data | Maintain reusable local utilities, architecture and development guidance, and shareable sample or synthetic datasets |

Initial service boundaries would use versioned HTTP/JSON with timeouts and request identifiers. The orchestrator would own the public API, coordinate internal requests, and pass request metadata into evaluation and observability. Specific contracts will be defined when a milestone introduces the first caller.

For LLM integration, the orchestrator would assemble inference inputs and consume structured responses with usage and latency metadata. An initial adapter would establish the provider contract before the dedicated model gateway takes ownership. Local and hosted providers are candidates.

For RAG, the Python service would ingest and index chunks with source metadata in Qdrant. It would return ranked passages and citations to the orchestrator, which would assemble context and request inference. Evaluation would measure retrieval quality separately from answer quality.

For MCP, the orchestrator would host the MCP client, discover tool schemas from registered servers, and authorize each invocation before dispatch. Server transport, access boundaries, and approval requirements will be designed with the first tools.
