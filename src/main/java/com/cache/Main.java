package com.cache;

public class Main {
    public static void main(String[] args) {
        LRUCache<String, String> cache = new LRUCache<>(3);

        System.out.println("=== LRU Cache Demo ===\n");

        cache.put("A", "Apple");
        cache.put("B", "Ball");
        cache.put("C", "Cat");
        System.out.println("Added A, B, C");

        System.out.println("Getting A: " + cache.get("A"));

        cache.put("D", "Dog");
        System.out.println("Added D (should evict least used)");

        System.out.println("\nResults:");
        System.out.println("A: " + cache.get("A"));
        System.out.println("B: " + cache.get("B"));
        System.out.println("C: " + cache.get("C"));
        System.out.println("D: " + cache.get("D"));

        System.out.println("\nHit Ratio: " + cache.getHitRatio());
        System.out.println("Evictions: " + cache.getEvictions());
    }
}
