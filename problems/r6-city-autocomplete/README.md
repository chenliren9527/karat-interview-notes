# City Autocomplete

Prefix search over the list of supported cities, with an in-memory cache in
front of the source list. Used by the address form.

## Build and test

```bash
mvn test
```

## Usage

```java
CityAutocomplete autocomplete = new CityAutocomplete();
autocomplete.addCity("Berlin");
autocomplete.search("Ber");   // ["Berlin"]
```

## Layout

```
src/main/java/com/example/cities/
└── CityAutocomplete.java
```

Background and a longer walkthrough: [main notes](../../README.md) §2.11.
