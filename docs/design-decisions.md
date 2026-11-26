# Initial design decisions

| Decision | Rationale |
| --- | --- |
| Java 21 for orchestration | Spring Boot provides a mature HTTP and testing stack, and Java supports typed contracts and concurrent workflows. |
| Python for AI and ML workloads | The Python ecosystem supports data processing, numerical experiments, embeddings, and model evaluation. |
| Monorepo with independent modules | API changes and documentation can evolve together, while services own their dependencies and build lifecycles. |
| Local-first development | A loopback server and local tests give contributors a reproducible foundation. |
| Incremental milestones | Each milestone introduces a testable capability and provides evidence for the next design decision. |
| Defer infrastructure until there is a caller | Standalone execution keeps setup small while service, storage, and messaging needs emerge. |
| Defer model provider selection | The first integration milestone can compare providers on capabilities, latency, and cost before setting a contract. |
| Establish a working backend first | Health, metadata, configuration, and tests provide a baseline for subsequent AI work. |
