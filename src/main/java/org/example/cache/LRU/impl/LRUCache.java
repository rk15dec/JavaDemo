package org.example.cache.LRU.impl;

import java.util.HashMap;
import java.util.Map;

public class LRUCache<K, V> {
    private final int capacity;
    private final Map<K, Node<K, V>> map;
    private final DoublyLinkedList<K, V> dll;

    public LRUCache(int capacity) {
        this.capacity = capacity;
        this.map = new HashMap<>();
        this.dll = new DoublyLinkedList<>();
    }

    public synchronized V get(K key) {
        if (!map.containsKey(key)) {
            printDLL();
            return null;
        }
        Node<K, V> node = map.get(key);
        dll.moveToFront(node);
        printDLL();
        return node.value;
    }

    public synchronized void put(K key, V value) {
        if (map.containsKey(key)) {
            Node<K, V> node = map.get(key);
            node.value = value;
            dll.moveToFront(node);
        } else {
            if (map.size() == capacity) {
                Node<K, V> lru = dll.removeLast();
                if (lru != null) map.remove(lru.key);
            }
            Node<K, V> newNode = new Node<>(key, value);
            dll.addFirst(newNode);
            map.put(key, newNode);
        }
        printDLL();
    }

    public synchronized void remove(K key) {
        if (!map.containsKey(key)) {
            printDLL();
            return;
        }
        Node<K, V> node = map.get(key);
        dll.remove(node);
        map.remove(key);
        printDLL();
    }

    /**
     * Prints the current state of the doubly linked list (DLL) from head to tail.
     */
    private void printDLL() {
        Node<K, V> current = dll.getHead();
        System.out.print("DLL: ");
        while (current != null) {
            System.out.print("(" + current.key + ", " + current.value + ") ");
            current = current.next;
            if (current != null && current.key == null && current.value == null) break; // Stop at dummy tail
        }
        System.out.println();
    }
}
