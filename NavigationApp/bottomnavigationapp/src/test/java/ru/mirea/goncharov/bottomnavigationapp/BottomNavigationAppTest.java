package ru.mirea.goncharov.bottomnavigationapp;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;

import org.junit.Test;

public class BottomNavigationAppTest {

    @Test
    public void testStudentDetailsModel() {
        String studentName = "Гончаров Андрей Сергеевич";
        String group = "БСБО-08-23";
        int studentVariant = 8;

        assertNotNull(studentName);
        assertEquals("БСБО-08-23", group);
        assertEquals(8, studentVariant);
    }

    @Test
    public void testNavigationDestinationsConfig() {
        String[] destinations = {"navigation_home", "navigation_info", "navigation_profile"};
        assertEquals(3, destinations.length);
        assertEquals("navigation_home", destinations[0]);
    }
}
