package com.cache;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class LRUCacheTest {

    @Test
    void testBasicOperations() {
        LRUCache<String, Integer> cache = new LRUCache<>(2);

        cache.put("one", 1);
        cache.put("two", 2);

        assertEquals(1, cache.get("one"));
        assertEquals(2, cache.get("two"));
        assertEquals(2, cache.size());
    }

    @Test
    void testEviction() {
        LRUCache<String, Integer> cache = new LRUCache<>(2);

        cache.put("one", 1);
        cache.put("two", 2);
        cache.get("one"); // makes "one" most recent
        cache.put("three", 3); // should evict "two"

        assertNull(cache.get("two"));
        assertEquals(1, cache.get("one"));
        assertEquals(3, cache.get("three"));
    }
}
