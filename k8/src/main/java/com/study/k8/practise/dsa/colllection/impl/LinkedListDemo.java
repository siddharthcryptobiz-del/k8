package com.study.k8.practise.dsa.colllection.impl;

// Node class representing a single element in the Linked List
class Node {
    int data; // Data of the node
    Node next; // Reference to the next node in the list

    // Constructor to create a new node
    public Node(int data) {
        this.data = data;
        this.next = null; // Initially the next node is null
    }
}

// LinkedList class that contains methods for linked list operations
class LinkedList {
    Node head; // Reference to the first node in the list

    // Constructor to initialize an empty linked list
    public LinkedList() {
        head = null;
    }

    // Method to add a new node at the end of the linked list
    public void append(int data) {
        Node newNode = new Node(data); // Create a new node with the given data
        if (head == null) {
            head = newNode; // If the list is empty, make the new node the head
        } else {
            Node current = head; // Start from the head of the list
            while (current.next != null) {
                current = current.next; // Traverse to the last node
            }
            current.next = newNode; // Add the new node at the end of the list
        }
    }

    // Method to insert a new node at the beginning of the linked list
    public void insertAtBeginning(int data) {
        Node newNode = new Node(data); // Create a new node
        newNode.next = head; // Set the next reference of the new node to the current head
        head = newNode; // Make the new node the new head of the list
    }

    // Method to delete the first node from the linked list
    public void deleteFirst() {
        if (head != null) {
            head = head.next; // Move the head pointer to the next node, effectively removing the first node
        } else {
            System.out.println("List is already empty.");
        }
    }

    // Method to print the entire linked list
    public void printList() {
        if (head == null) {
            System.out.println("The list is empty.");
            return;
        }
        Node current = head;
        while (current != null) {
            System.out.print(current.data + " -> "); // Print the data of the current node
            current = current.next; // Move to the next node
        }
        System.out.println("null"); // Indicating the end of the list
    }

    public int length() {
        int count = 0;
        while (head.next != null) {
            count++;
        }
        return count;
    }

    // utility methods

    public int getMiddle() {

        Node slow = head;
        Node fast = head;
        while (fast != null && fast.next != null) {
          slow=slow.next;
          fast=fast.next.next;
        }
        return slow.data;
    }

    public void add(int position, int data) {
        Node newNode = new Node(data);
        if (head == null) {
            head = newNode;
            return;
        }

        // Traverse to the node before the insertion point
        Node temp = head;
        for (int i = 1; i < position; i++) {
            temp = temp.next;
        }

        // Insert the new node
        newNode.next = temp.next;
        temp.next = newNode;
    }


    public Node reverseList(Node head) {
        // Base case: empty list or single node
        if (head == null || head.next == null) {
            return head;
        }
        // Recursively reverse the rest of the list
        Node newHead = reverseList(head.next);
        head.next.next = head; // Make the next node point to current
        head.next = null;      // Set current node's next to null
        return newHead;        // Return new head of the reversed list
    }
}

public class LinkedListDemo {
    public static void main(String[] args) {
        LinkedList list = new LinkedList(); // Create a new linked list

        list.append(10); // Add 10 to the list
        list.append(20); // Add 20 to the list
        list.append(30); // Add 30 to the list
        list.append(40); // Add 30 to the list
        list.printList(); // Print the list: 10 -> 20 -> 30 -> null

        System.out.println("Reverse list :  ");
        Node reversed = list.reverseList(list.head);
        System.out.println(reversed.toString());


//        list.insertAtBeginning(5); // Insert 5 at the beginning of the list
//        list.printList(); // Print the list: 5 -> 10 -> 20 -> 30 -> null
//
//        list.deleteFirst(); // Delete the first element (5)
//        list.printList(); // Print the list: 10 -> 20 -> 30 -> null
//        System.out.println(list.getMiddle());
//        list.add(4,25);
//        list.printList();
    }
}



//merge two sorted list
//        nth parindrome
// rotate array n times
//

