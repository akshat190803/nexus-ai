# NexusAI development roadmap

## Milestone 0 — Environment and Repository Foundation

- [x] Local development environment inspection
- [x] Java installation and configuration
- [x] Maven installation and configuration
- [x] Python installation and configuration
- [x] Git configuration verification
- [x] Monorepo initialization
- [x] Spring Boot application initialization
- [x] Basic health endpoint
- [x] Platform information endpoint
- [x] Basic automated tests
- [x] Architecture documentation
- [x] Local development documentation

## Milestone 1 — LLM Fundamentals and Integration

- [ ] Understand LLM inference
- [ ] Explore available model providers
- [ ] Compare local and hosted LLMs
- [ ] Understand tokenization
- [ ] Understand context windows
- [ ] Understand system and user prompts
- [ ] Explore LLM API request and response structures
- [ ] Implement direct LLM API integration
- [ ] Implement chat endpoint
- [ ] Introduce provider abstraction
- [ ] Record token usage and latency
- [ ] Explore temperature and sampling
- [ ] Implement structured model responses
- [ ] Implement conversation management
- [ ] Implement streaming responses

## Milestone 2 — Embeddings and Vector Search

- [ ] Understand text embeddings
- [ ] Explore vector representations
- [ ] Implement cosine similarity
- [ ] Implement Euclidean distance
- [ ] Implement dot product similarity
- [ ] Build an in-memory vector search engine
- [ ] Implement Top-K similarity search
- [ ] Explore approximate nearest-neighbor search
- [ ] Integrate Qdrant
- [ ] Implement metadata filtering
- [ ] Benchmark vector retrieval

## Milestone 3 — Retrieval-Augmented Generation

- [ ] Initialize Python RAG service
- [ ] Implement document ingestion
- [ ] Implement PDF and text processing
- [ ] Explore document chunking strategies
- [ ] Generate document embeddings
- [ ] Persist embeddings in a vector database
- [ ] Implement semantic retrieval
- [ ] Implement context augmentation
- [ ] Generate grounded responses
- [ ] Implement source citations
- [ ] Integrate RAG service with Java orchestrator

## Milestone 4 — Advanced Retrieval

- [ ] Implement BM25 keyword search
- [ ] Implement hybrid search
- [ ] Implement document reranking
- [ ] Implement semantic chunking
- [ ] Implement query rewriting
- [ ] Implement query decomposition
- [ ] Implement parent-child retrieval
- [ ] Implement context compression
- [ ] Implement parallel retrieval
- [ ] Benchmark retrieval strategies

## Milestone 5 — MCP and Tool Calling

- [ ] Understand LLM function calling
- [ ] Understand tool schemas
- [ ] Understand JSON-RPC
- [ ] Understand MCP host, client and server architecture
- [ ] Implement Python MCP server
- [ ] Implement Java MCP client
- [ ] Implement tool discovery
- [ ] Implement tool invocation
- [ ] Explore MCP transports
- [ ] Implement filesystem tools
- [ ] Implement GitHub tools
- [ ] Implement knowledge retrieval tools

## Milestone 6 — Agent Orchestration

- [ ] Implement an agent execution loop
- [ ] Implement execution state management
- [ ] Implement dynamic tool selection
- [ ] Implement task planning
- [ ] Implement concurrent task execution
- [ ] Implement tool-call limits
- [ ] Implement execution timeouts
- [ ] Implement cancellation
- [ ] Implement agent memory
- [ ] Explore multi-agent collaboration
- [ ] Implement human approval workflows

## Milestone 7 — AI Guardrails and Security

- [ ] Implement configurable guardrail pipeline
- [ ] Implement input validation
- [ ] Implement output validation
- [ ] Explore direct and indirect prompt injection
- [ ] Implement sensitive information detection
- [ ] Implement data redaction
- [ ] Implement structured output validation
- [ ] Implement independent tool authorization
- [ ] Implement rule-based content classification
- [ ] Explore ML-based safety classifiers
- [ ] Implement groundedness verification
- [ ] Perform adversarial testing

## Milestone 8 — Model Gateway and Cost Optimization

- [ ] Initialize model gateway service
- [ ] Integrate multiple model providers
- [ ] Implement model routing
- [ ] Implement exact response caching
- [ ] Implement semantic caching
- [ ] Implement token budgeting
- [ ] Implement context optimization
- [ ] Implement conversation summarization
- [ ] Explore prompt caching
- [ ] Implement request batching
- [ ] Implement rate limiting
- [ ] Implement circuit breakers
- [ ] Implement retry and fallback mechanisms
- [ ] Implement inference cost accounting
- [ ] Benchmark optimization strategies

## Milestone 9 — Evaluation and Observability

- [ ] Create evaluation datasets
- [ ] Measure Precision@K
- [ ] Measure Recall@K
- [ ] Measure mean reciprocal rank
- [ ] Measure answer relevance
- [ ] Measure faithfulness
- [ ] Evaluate groundedness
- [ ] Explore LLM-as-a-judge
- [ ] Implement AI regression testing
- [ ] Implement distributed request tracing
- [ ] Monitor token consumption
- [ ] Measure model latency
- [ ] Compare inference costs
- [ ] Build evaluation reports

## Milestone 10 — Core Machine Learning and Model Experiments

- [ ] Vector and matrix operations
- [ ] Linear algebra experiments
- [ ] Gradient descent
- [ ] Linear regression
- [ ] Logistic regression
- [ ] Text classification
- [ ] Train a small guardrail classifier
- [ ] Neural network fundamentals
- [ ] Attention mechanism implementation
- [ ] Transformer architecture experiments
- [ ] Small pretrained model experiments
- [ ] Fine-tuning
- [ ] LoRA experiments
- [ ] Quantization
- [ ] Local inference benchmarking
