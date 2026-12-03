# Installing Java & tools

## 1. Install a JDK (21 or newer)
- **Windows / macOS / Linux:** download *Eclipse Temurin* from <https://adoptium.net> (or use Oracle JDK / Microsoft Build of OpenJDK).
- macOS (Homebrew): `brew install --cask temurin`
- Ubuntu/Debian: `sudo apt install openjdk-21-jdk`
- Verify: `java -version` and `javac -version`

## 2. Set JAVA_HOME (if needed)
- Linux/macOS: `export JAVA_HOME=$(/usr/libexec/java_home)` (mac) or the JDK folder path (Linux)
- Windows: *System Properties → Environment Variables → New → JAVA_HOME*

## 3. Pick an editor / IDE
- **IntelliJ IDEA Community** (recommended), **VS Code** + *Extension Pack for Java*, or **Eclipse**.

## 4. Optional tools
- **Git** – <https://git-scm.com>
- **Maven** – <https://maven.apache.org> (lesson 21), or use the IDE's built-in Maven

## 5. Run an example
```bash
java lessons/01-introduction-and-setup/code/HelloWorld.java    # source-file mode
```
