package com.example.cities;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class V2AcceptanceTest {

    private CityAutocomplete autocomplete;

    @BeforeEach
    void setUp() {
        autocomplete = new CityAutocomplete();
    }

    @Test
    void duplicateAddDoesNotDuplicateSearchResults() {
        autocomplete.addCity("Berlin");
        autocomplete.addCity("Berlin");

        assertThat(autocomplete.search("Ber")).containsExactly("Berlin");
    }

    @Test
    void removeCityInvalidatesWarmPrefixesAndOtherPrefixesStillWork() {
        autocomplete.addCity("Paris");
        autocomplete.addCity("Palermo");
        autocomplete.addCity("Berlin");
        assertThat(autocomplete.search("Pa")).containsExactly("Paris", "Palermo");
        assertThat(autocomplete.search("B")).containsExactly("Berlin");

        assertThat(autocomplete.removeCity("Paris")).isTrue();

        assertThat(autocomplete.search("Pa")).containsExactly("Palermo");
        assertThat(autocomplete.search("B")).containsExactly("Berlin");
        assertThat(autocomplete.removeCity("Paris")).isFalse();
    }

    @Test
    void removingAbsentCityReturnsFalseWithoutChangingState() {
        autocomplete.addCity("Bern");
        assertThat(autocomplete.search("Be")).containsExactly("Bern");

        assertThat(autocomplete.removeCity("Berlin")).isFalse();

        assertThat(autocomplete.search("Be")).containsExactly("Bern");
        assertThat(autocomplete.removeCity("Bern")).isTrue();
        assertThat(autocomplete.search("Be")).isEmpty();
    }

    @Test
    void removedCityCanBeAddedAgainImmediately() {
        autocomplete.addCity("Rome");
        assertThat(autocomplete.search("Ro")).containsExactly("Rome");
        assertThat(autocomplete.removeCity("Rome")).isTrue();
        assertThat(autocomplete.search("Ro")).isEmpty();

        autocomplete.addCity("Rome");

        assertThat(autocomplete.search("Ro")).containsExactly("Rome");
    }

    @Test
    void invalidWriteInputsAreRejectedWithoutMutation() {
        autocomplete.addCity("Paris");

        assertThatThrownBy(() -> autocomplete.addCity(null)).isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> autocomplete.addCity("  ")).isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> autocomplete.removeCity(null)).isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> autocomplete.removeCity("\t")).isInstanceOf(IllegalArgumentException.class);

        assertThat(autocomplete.search("P")).containsExactly("Paris");
    }
}
