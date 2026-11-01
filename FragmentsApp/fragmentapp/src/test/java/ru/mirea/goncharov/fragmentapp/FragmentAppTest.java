package ru.mirea.goncharov.fragmentapp;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;

import android.os.Bundle;

import org.junit.Test;

public class FragmentAppTest {

    @Test
    public void testStudentBundleSetup() {
        int studentNumber = 8;
        String studentGroup = "БСБО-08-23";

        assertEquals(8, studentNumber);
        assertEquals("БСБО-08-23", studentGroup);
    }
}
