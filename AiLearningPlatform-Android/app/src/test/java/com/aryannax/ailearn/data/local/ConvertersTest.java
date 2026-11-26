package com.aryannax.ailearn.data.local;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;

import org.junit.Test;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/** Plain-JVM unit tests for the Room JSON type converters. */
public class ConvertersTest {

    @Test
    public void listToJsonAndBack() {
        List<String> tags = Arrays.asList("algebra", "basics");
        String json = Converters.fromListToString(tags);
        List<String> restored = Converters.fromStringList(json);
        assertEquals(tags, restored);
    }

    @Test
    public void emptyListRoundTrip() {
        List<String> empty = Collections.emptyList();
        String json = Converters.fromListToString(empty);
        assertEquals("[]", json);
        assertEquals(empty, Converters.fromStringList(json));
    }

    @Test
    public void nullRoundTrip() {
        assertNull(Converters.fromListToString(null));
        assertNull(Converters.fromStringList(null));
        assertNull(Converters.fromStringList(""));
    }
}
