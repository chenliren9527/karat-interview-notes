# City Autocomplete Admin

Java 17 · JUnit 5 · AssertJ · Maven.

`CityAutocomplete` provides cached case-sensitive prefix search over an in-memory city list. Existing search results are unmodifiable and preserve insertion order for equal prefixes. `addCity` already invalidates cached results.

## Admin write requirements

- Repeated `addCity(city)` calls for the same city must not produce duplicates.
- Implement `public boolean removeCity(String city)`: return `true` when an existing city was removed, `false` when it was absent.
- Adds, duplicate adds, removals and re-adding a removed city must be reflected immediately even when related prefixes are cached.
- `addCity` and `removeCity` must reject null or blank input with `IllegalArgumentException` without changing state.
- Search results remain unmodifiable, case-sensitive and in stable insertion order.
- Existing `search` and `addCity` signatures and behavior must remain compatible.

The service is single-threaded; thread safety is not required.

## Build and test

```bash
mvn test
```
