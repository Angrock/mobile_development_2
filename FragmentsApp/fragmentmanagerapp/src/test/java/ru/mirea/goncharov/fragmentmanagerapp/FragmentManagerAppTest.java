package ru.mirea.goncharov.fragmentmanagerapp;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;

import org.junit.Test;

public class FragmentManagerAppTest {

    @Test
    public void testCountryModel() {
        Country country = new Country(
                "Россия", "Москва", "146 млн", "17 098 246 кв. км", "RUB", "🇷🇺", "Описание"
        );
        assertNotNull(country);
        assertEquals("Россия", country.getName());
        assertEquals("Москва", country.getCapital());
        assertEquals("146 млн", country.getPopulation());
        assertEquals("🇷🇺", country.getFlagEmoji());
        assertEquals("RUB", country.getCurrency());
    }

    @Test
    public void testCountryComparison() {
        Country c1 = new Country("Китай", "Пекин", "1.41 млрд", "9.6 млн кв. км", "CNY", "🇨🇳", "Описание");
        Country c2 = new Country("Германия", "Берлин", "84 млн", "357 тыс кв. км", "EUR", "🇩🇪", "Описание");

        assertNotNull(c1);
        assertNotNull(c2);
        assertEquals("Китай", c1.getName());
        assertEquals("Германия", c2.getName());
    }
}
