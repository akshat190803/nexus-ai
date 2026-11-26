# Development guide

## Local prerequisites

Use Java 21, Git, and Python 3.11 or a compatible newer stable release with pip and virtual environments. The Maven Wrapper pins Maven for builds. A standalone Maven installation is useful for system-level checks. On macOS, use the Xcode Command Line Tools and Homebrew for toolchain setup.

The foundation was set up on Apple Silicon (arm64) with macOS 27.0 (26A428) and zsh.

| Tool | Verified version |
| --- | --- |
| Xcode Command Line Tools | 27.2.0.0.1792721180 |
| Homebrew | 7.0.16 |
| Git | 2.56.1 |
| Java and javac | Homebrew OpenJDK 21.0.13.1 |
| System Maven | 3.10.2 with Java 21 |
| Maven Wrapper distribution | Maven 3.9.16 |
| Python | 3.13.18 |
| pip | 26.2.2 |

The existing Temurin 17 installation, Homebrew OpenJDK 27 installation, Apple Python 3.9.6, and zsh startup settings were retained. Git already had an identity configured. Java 21 and Python 3.13 were installed using native Homebrew packages.

## macOS setup

If the Xcode Command Line Tools are missing, run `xcode-select --install` and complete the macOS installer prompt. If Homebrew is missing, follow the [official Homebrew installation instructions](https://brew.sh/) and apply the shell setup printed by its installer. Install only missing packages.

```sh
brew install openjdk@21 python@3.13
# If Git or system Maven is missing, install the relevant formula.
brew install git maven
```

On this Mac, the existing Homebrew setup already puts `brew`, `mvn`, and `git` on PATH. Run the following from the NexusAI root in each terminal session. The script sets `JAVA_HOME` and gives the selected Java and Python tools precedence for that session.

```sh
. ./scripts/use-homebrew-toolchain.sh
java -version
javac -version
mvn -version
python3 --version
python3 -m pip --version
git --version
brew --version
```

If using another JDK 21 distribution, set `JAVA_HOME` to its JDK home and prepend `$JAVA_HOME/bin` to PATH. Confirm Maven reports Java 21.

## Python virtual environments

Create one from the root for local experiments. Activate it before running Python tools and deactivate it when finished.

```sh
python3 -m venv .venv
. .venv/bin/activate
python -m pip --version
deactivate
```

Create module-specific virtual environments when Python modules gain their own dependencies. The orchestrator needs only Java at runtime.

## Build, run, and test

From the NexusAI root after selecting Java 21:

```sh
cd ai-orchestrator
./mvnw -version
./mvnw clean verify
./mvnw spring-boot:run
```

The JUnit 5 tests start the application on an ephemeral loopback port and close it after the suite. Mockito is available through Spring Boot Test.

Run the packaged application with `java -jar target/ai-orchestrator-0.1.0.jar`. Use `./mvnw -o verify` after the Wrapper distribution and build dependencies are cached. Use the [root README](../README.md) for environment overrides and HTTP checks.

## IntelliJ IDEA

1. Use **File → Open** and select `nexus-ai/ai-orchestrator/pom.xml`. Open it as a project.
2. In **Project Structure → SDKs**, add Java 21 if needed. For Homebrew, select the directory returned by `brew --prefix openjdk@21` plus `/libexec/openjdk.jdk/Contents/Home`. Set the Project SDK to Java 21.
3. Under **Settings → Build, Execution, Deployment → Build Tools → Maven**, select the Maven Wrapper. Set the Maven importing and runner JDK to Java 21.
4. Reload the Maven project. To run or test from the IDE, invoke the Maven goals `spring-boot:run` or `verify` from the Maven tool window.

## Repository conventions

- Run Git commands from the NexusAI root and service build commands from the owning module.
- Give each future executable module an independent build, tests, README, and setup instructions.
- Keep REST paths versioned and environment variables documented in the relevant module.
- Keep local credentials, build outputs, model weights, and private or large datasets out of Git. Use small synthetic fixtures for shared data.
- Record architectural decisions in `docs/design-decisions.md` and update the roadmap after verification.
