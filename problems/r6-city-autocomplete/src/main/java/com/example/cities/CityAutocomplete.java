package com.example.cities;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Prefix search over the city list, cached in memory.
 */
public class CityAutocomplete {

    private final List<String> cities = new ArrayList<>();
    private final Map<String, List<String>> cache = new HashMap<>();

    public List<String> search(String prefix) {
        if (cache.containsKey(prefix)) {
            return cache.get(prefix);
        }
        List<String> matches = cities.stream()
                .filter(city -> city.startsWith(prefix))
                .toList();
        cache.put(prefix, matches);
        return matches;
    }

    public void addCity(String city) {
        cities.add(city);
    }
}
