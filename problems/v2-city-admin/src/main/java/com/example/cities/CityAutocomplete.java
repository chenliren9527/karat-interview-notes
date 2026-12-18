package com.example.cities;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class CityAutocomplete {

    private final List<String> cities = new ArrayList<>();
    private final Map<String, List<String>> cache = new HashMap<>();

    public List<String> search(String prefix) {
        return cache.computeIfAbsent(prefix, p -> cities.stream()
                .filter(city -> city.startsWith(p))
                .toList());
    }

    public void addCity(String city) {
        cities.add(city);
        cache.clear();
    }

    public boolean removeCity(String city) {
        throw new UnsupportedOperationException("removeCity is not implemented yet");
    }
}
