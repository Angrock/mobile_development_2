package ru.mirea.goncharov.resultapifragmentapp;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;

import org.junit.Test;

public class ResultApiAppTest {

    @Test
    public void testResultKeys() {
        String requestKey = "requestKey";
        String responseKey = "responseKey";

        assertNotNull(requestKey);
        assertNotNull(responseKey);
        assertEquals("requestKey", requestKey);
        assertEquals("responseKey", responseKey);
    }
}
