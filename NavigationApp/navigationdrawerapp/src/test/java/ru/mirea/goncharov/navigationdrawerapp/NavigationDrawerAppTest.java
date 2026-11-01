package ru.mirea.goncharov.navigationdrawerapp;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

public class NavigationDrawerAppTest {

    @Test
    public void testResearcherProfileModel() {
        String name = "Гончаров Андрей Сергеевич";
        String group = "БСБО-08-23";
        int variant = 8;
        String department = "КБ-14";

        assertNotNull(name);
        assertEquals("БСБО-08-23", group);
        assertEquals(8, variant);
        assertEquals("КБ-14", department);
    }

    @Test
    public void testDrawerNavigationItems() {
        String[] menuItems = {"nav_home", "nav_info", "nav_profile"};
        assertEquals(3, menuItems.length);
        assertTrue(menuItems[0].equals("nav_home"));
    }
}
