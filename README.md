# SOAP Calculator & Text Analyzer

A Java web services assignment: two independent SOAP services published from a single server, plus a console client to call them. University assignment for a Distributed Systems / Data Communications course.

## What it does

- **Calculator service** – sum, subtraction, multiplication, division, power, square root, and basic stats (max, min, mean, median, mode, standard deviation) over a list of numbers.
- **Text Analyzer service** – word/character/sentence counting, word occurrences, most/least used word, and word replacement.
- Both services are published as JAX-WS (`jakarta.jws`) SOAP endpoints at `http://localhost:8080/calculator` and `http://localhost:8080/text-analyzer`.
- `Console.java` provides a simple menu-driven client to try the services out.

## Structure

- `Server.java` – publishes both endpoints.
- `calculator/` – `Calculator` interface + `CalculatorImpl`.
- `textanalyzer/` – `TextAnalyzer` interface + `TextAnalyzerImpl`.
- `Client.java` / `Console.java` – client-side calls and CLI menu.

## Running it

Start the server, then run the client/console from your IDE or with Gradle:

```bash
./gradlew run
```
