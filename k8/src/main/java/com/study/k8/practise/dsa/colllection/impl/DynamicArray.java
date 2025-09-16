package com.study.k8.practise.dsa.colllection.impl;


    public class DynamicArray<T> {
        private Object[] array;  // Array to hold the elements
        private int size;        // Number of elements in the array
        private static final int INITIAL_CAPACITY = 10;  // Initial capacity of the array

        // Constructor
        public DynamicArray() {
            array = new Object[INITIAL_CAPACITY];
            size = 0;
        }

        // Method to get the current size (number of elements in the array)
        public int size() {
            return size;
        }

        // Method to check if the array is empty
        public boolean isEmpty() {
            return size == 0;
        }

        // Method to add an element to the end of the dynamic array
        public void add(T element) {
            // If the array is full, resize it
            if (size == array.length) {
                resize(array.length * 2);  // Double the size of the array
            }
            array[size++] = element;  // Add the new element and increment size
        }

        // Method to remove the last element from the dynamic array
        public T remove() {
            if (size == 0) {
                throw new IndexOutOfBoundsException("Array is empty");
            }
            T element = (T) array[--size];  // Get the last element and decrease the size
            array[size] = null;  // Clear the reference to the removed element
            return element;
        }

        // Method to get an element at a specific index
        public T get(int index) {
            if (index < 0 || index >= size) {
                throw new IndexOutOfBoundsException("Index out of bounds");
            }
            return (T) array[index];
        }

        // Method to set an element at a specific index
        public void set(int index, T element) {
            if (index < 0 || index >= size) {
                throw new IndexOutOfBoundsException("Index out of bounds");
            }
            array[index] = element;
        }

        // Method to remove an element at a specific index
        public void removeAt(int index) {
            if (index < 0 || index >= size) {
                throw new IndexOutOfBoundsException("Index out of bounds");
            }
            for (int i = index; i < size - 1; i++) {
                array[i] = array[i + 1];
            }
            array[--size] = null;  // Remove the last element
        }

        // Method to resize the array
        private void resize(int newCapacity) {
            Object[] newArray = new Object[newCapacity];
            System.arraycopy(array, 0, newArray, 0, size);  // Copy existing elements to the new array
            array = newArray;  // Set the array to the new array
        }

        // Method to display the elements in the array (for testing purposes)
        public void printArray() {
            for (int i = 0; i < size; i++) {
                System.out.print(array[i] + " ");
            }
            System.out.println();
        }


        public static void main(String[] args) {
            DynamicArray<Integer> dynamicArray = new DynamicArray<>();

            // Adding elements
            dynamicArray.add(1);
            dynamicArray.add(2);
            dynamicArray.add(3);
            dynamicArray.add(4);

            System.out.println("Array after adding elements:");
            dynamicArray.printArray();  // Output: 1 2 3 4

            // Getting an element at a specific index
            System.out.println("Element at index 2: " + dynamicArray.get(2));  // Output: 3

            // Setting an element at a specific index
            dynamicArray.set(2, 5);
            System.out.println("Array after setting element at index 2:");
            dynamicArray.printArray();  // Output: 1 2 5 4

            // Removing the last element
            dynamicArray.remove();
            System.out.println("Array after removing the last element:");
            dynamicArray.printArray();  // Output: 1 2 5

            // Removing an element at a specific index
            dynamicArray.removeAt(1);
            System.out.println("Array after removing element at index 1:");
            dynamicArray.printArray();  // Output: 1 5
        }
    }

