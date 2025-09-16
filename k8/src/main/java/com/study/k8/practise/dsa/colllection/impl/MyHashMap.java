package com.study.k8.practise.dsa.colllection.impl;

import java.util.LinkedList;

class MyHashMap<K, V> {
    private static final int INITIAL_CAPACITY = 16;
    private LinkedList<Entry<K, V>>[] table;

    public MyHashMap() {
        table = new LinkedList[INITIAL_CAPACITY];
        for (int i = 0; i < table.length; i++) {
            table[i] = new LinkedList<>();
        }
    }

    // Entry class representing a key-value pair
    private static class Entry<K, V> {
        K key;
        V value;

        Entry(K key, V value) {
            this.key = key;
            this.value = value;
        }
    }

    // Hash function to get the index for the bucket
    private int getBucketIndex(K key) {
        return key.hashCode() % table.length;
    }

    // Put method to add key-value pairs
    public void put(K key, V value) {
        int index = getBucketIndex(key);
        LinkedList<Entry<K, V>> bucket = table[index];

        for (Entry<K, V> entry : bucket) {
            if (entry.key.equals(key)) {
                entry.value = value;  // Update the value if key exists
                return;
            }
        }
        bucket.add(new Entry<>(key, value));  // Add new entry if key doesn't exist
    }

    // Get method to retrieve a value by key
    public V get(K key) {
        int index = getBucketIndex(key);
        LinkedList<Entry<K, V>> bucket = table[index];

        for (Entry<K, V> entry : bucket) {
            if (entry.key.equals(key)) {
                return entry.value;  // Return value if key is found
            }
        }
        return null;  // Return null if key is not found
    }

    // Remove method to delete a key-value pair
    public void remove(K key) {
        int index = getBucketIndex(key);
        LinkedList<Entry<K, V>> bucket = table[index];

        for (Entry<K, V> entry : bucket) {
            if (entry.key.equals(key)) {
                bucket.remove(entry);  // Remove entry if key is found
                return;
            }
        }
    }

    // Size method to return the number of key-value pairs
    public int size() {
        int size = 0;
        for (LinkedList<Entry<K, V>> bucket : table) {
            size += bucket.size();
        }
        return size;
    }

    // Check if the map contains a key
    public boolean containsKey(K key) {
        int index = getBucketIndex(key);
        LinkedList<Entry<K, V>> bucket = table[index];

        for (Entry<K, V> entry : bucket) {
            if (entry.key.equals(key)) {
                return true;
            }
        }
        return false;
    }


        public static void main(String[] args) {
            MyHashMap<String, Integer> map = new MyHashMap<>();

            map.put("One", 1);
            map.put("Two", 2);
            map.put("Three", 3);

            System.out.println("Value for key 'One': " + map.get("One"));  // Output: 1
            System.out.println("Value for key 'Two': " + map.get("Two"));  // Output: 2
            System.out.println("Contains 'Three': " + map.containsKey("Three"));  // Output: true

            map.remove("Two");
            System.out.println("Contains 'Two' after removal: " + map.containsKey("Two"));  // Output: false
            System.out.println("Size of map: " + map.size());  // Output: 2
        }


}
