# Bitcoin Price in Words

## Problem Statement

Given a public API, Bitcoin price is to be fetched, converting the integer value from rupees into the Indian numbering format (Lakhs, Crores) expressed as English words.

**Example output:**
```
Bitcoin price: Sixty Nine Lakh Twenty Three Thousand Three Hundred Thirty One
```

---

### Core Idea

The application has two distinct responsibilities: **fetching** the price and **formatting** it. These are kept completely separate.

1. A `BitcoinService` makes a GET request to the CoinGecko API and extracts the INR value from the JSON response.
2. A `NumberToWordsConverter` takes that raw `long` and feeds it into ICU4J's `RuleBasedNumberFormat` engine along with custom Indian numbering rules (lakhs, crores), producing the final English string.
3. A `CommandLineRunner` wires both together — the app starts, runs, prints, and exits.

### Why ICU4J over Custom Logic

Both approaches produce the same result. ICU4J was chosen because:
- Self implemented number-to-words logic accumulates special cases (11–19, 100s, trailing zeros) that are bug-prone and hard to test.

- ICU4J's `RuleBasedNumberFormat` accepts a grammar definition; Indian formatting rules slot directly into it without modifying any Java logic.

- Writing it manually would reduce dependency but produce messier, less maintainable code with no meaningful reason.

### Why `RestTemplate` over `WebClient`

Both make HTTP calls. `RestTemplate` was chosen because:
- **Fits the execution model** — the app is a single-threaded CLI script. Synchronous operations will not produce major performace degradation.

- `WebClient` is the modern reactive alternative, but in this case its asynchronous capabilites will not give us any substantial benefit unless the use case specificed the use in concurrent fetched (for eg. about 1000 fetches per second).

### File Explanation

- **`BitcoinPriceWordsApplication`** — implements `CommandLineRunner` so Spring automatically calls `run()` on startup. Prints the result and exits.

- **`RestTemplateConfig`** — separate `RestTemplate` instantiation from business logic.

- **`BitcoinService`** — Fetch API and handle error specific to fetching.

- **`NumberToWordsConverter`** — Using ICU4J rule based number conversion.

---