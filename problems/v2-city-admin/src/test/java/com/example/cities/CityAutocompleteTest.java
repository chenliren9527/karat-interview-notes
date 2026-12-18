package com.example.cities;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class CityAutocompleteTest {

    @Test
    void returnsCitiesMatchingThePrefix() {
        CityAutocomplete autocomplete = new CityAutocomplete();
        autocomplete.addCity("Berlin");
        autocomplete.addCity("Bern");
        autocomplete.addCity("Paris");

        assertThat(autocomplete.search("Ber"))
                .containsExactlyInAnyOrder("Berlin", "Bern");
    }

    @Test
    void newCityIsVisibleImmediately() {
        CityAutocomplete autocomplete = new CityAutocomplete();

        assertThat(autocomplete.search("Ber")).isEmpty();
        autocomplete.addCity("Berlin");

        assertThat(autocomplete.search("Ber")).containsExactly("Berlin");
    }
}
