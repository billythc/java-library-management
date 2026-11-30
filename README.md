# Java Library Management

Academic Java project developed during Computer Science studies by Williams William Ikpe. Prepared for portfolio publication.

## Requirements

- JDK 21 (compilation verified with this version)
- Terminal with Bash or Zsh

## GenericLibrarySystem

Generic in-memory catalog with item addition, removal and display.

From the repository root:

```bash
mkdir -p out
javac -encoding UTF-8 -d out $(find src -name "*.java")
java -cp out Main
```

This is an in-memory educational demonstration, not a persistent production system.

## Verification

Source compilation was checked using JDK 21. No automated test suite is included.
