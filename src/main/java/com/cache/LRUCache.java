package com.cache;

import java.util.HashMap;
import java.util.Map;

public class LRUCache<K, V> {
    private final int capacity;
    private final Map<K, Node<K, V>> map;
    private final Node<K, V> head;
    private final Node<K, V> tail;

    // Statistics
    private int hits;
    private int misses;
    private int evictions;

    private static class Node<K, V> {
        K key;
        V value;
        Node<K, V> prev;
        Node<K, V> next;

        Node(K key, V value) {
            this.key = key;
            this.value = value;
        }
    }

    public LRUCache(int capacity) {
        if (capacity <= 0) {
            throw new IllegalArgumentException("Capacity must be positive");
        }
        this.capacity = capacity;
        this.map = new HashMap<>();
        this.head = new Node<>(null, null);
        this.tail = new Node<>(null, null);
        head.next = tail;
        tail.prev = head;
    }

    public synchronized V get(K key) {
        if (key == null) throw new IllegalArgumentException("Key cannot be null");

        Node<K, V> node = map.get(key);
        if (node == null) {
            misses++;
            return null;
        }

        removeNode(node);
        addToFront(node);
        hits++;
        return node.value;
    }

    public synchronized void put(K key, V value) {
        if (key == null || value == null)
            throw new IllegalArgumentException("Key and value cannot be null");

        Node<K, V> node = map.get(key);

        if (node != null) {
            node.value = value;
            removeNode(node);
            addToFront(node);
        } else {
            if (map.size() >= capacity) {
                Node<K, V> lru = tail.prev;
                if (lru != head) {
                    removeNode(lru);
                    map.remove(lru.key);
                    evictions++;
                }
            }

            node = new Node<>(key, value);
            map.put(key, node);
            addToFront(node);
        }
    }

    private void addToFront(Node<K, V> node) {
        node.next = head.next;
        node.prev = head;
        head.next.prev = node;
        head.next = node;
    }

    private void removeNode(Node<K, V> node) {
        node.prev.next = node.next;
        node.next.prev = node.prev;
    }

    public int size() { return map.size(); }
    public double getHitRatio() {
        int total = hits + misses;
        return total == 0 ? 0.0 : (double) hits / total;
    }
    public int getEvictions() { return evictions; }
}
