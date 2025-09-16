package com.study.k8.practise.dsa.colllection.impl;

import java.util.*;
import java.util.LinkedList;

public class BinarySearchTree {

    class Node {
        int data;
        Node left, right;

        public Node(int data) {
            this.data = data;
        }
    }

    Node root;

    public static void main(String[] args) {
        // input 50,2,80,60,4
        //insertion
        BinarySearchTree tbt = new BinarySearchTree();
        tbt.insert(50);
        tbt.insert(-2);
        tbt.insert(4);
        tbt.insert(80);
        tbt.insert(60);
        tbt.insert(4);


        //traversal

        tbt.inOrderTraversal(tbt.root);

        //searching
        tbt.search(4);

        //isValidTree
        tbt.isValidBST();

        //max depth
        System.out.println(tbt.getDepth());

        //max breadth
        System.out.println(tbt.getMaxBreadth());

        //kth smallest
        System.out.println(tbt.kthSmallest(tbt.root, 2));

        //invert binary tree
        Node inverted = tbt.invertTree(tbt.root);
        System.out.println("******************  INVERTED TREE   ******************");
        tbt.inOrderTraversal(inverted);
    }

    // Public method to start validation
    private boolean isValidBST() {
        return isValidBST(root, Long.MIN_VALUE, Long.MAX_VALUE);
    }

    // Helper method with range check
    private boolean isValidBST(Node node, long min, long max) {
        if (node == null) {
            return true; // An empty tree is a valid BST
        }

        // Check current node's value is in the valid range
        if (node.data <= min || node.data >= max) {
            return false;
        }

        // Recursively check left and right subtrees with updated ranges
        return isValidBST(node.left, min, node.data) &&
                isValidBST(node.right, node.data, max);
    }

    private void search(int key) {
        System.out.println("Given data found : " + searchRec(root, key));
    }

    private boolean searchRec(Node root, int key) {
        if (root == null) {
            return false;
        }
        if (root.data == key)
            return true;

        if (root.data > key)
            return searchRec(root.left, key);
        else
            return searchRec(root.right, key);
    }

    private void inOrderTraversal(Node root) {
        if (root == null) {
            return;
        }
        inOrderTraversal(root.left);
        System.out.println(root.data);
        inOrderTraversal(root.right);
    }


    private void insert(int key) {
        root = insertRec(root, key);
    }

    private Node insertRec(Node root, int key) {
        if (root == null) {
            root = new Node(key);
            return root;
        }
        if (root.data > key) {
            root.left = insertRec(root.left, key);
        } else {
            root.right = insertRec(root.right, key);
        }
        return root;
    }

    // Method to calculate the depth (height) of the BST
    public int getDepth() {
        return getDepthRec(root);
    }

    private int getDepthRec(Node node) {
        if (node == null) {
            return 0;
        }

        int leftDepth = getDepthRec(node.left);
        int rightDepth = getDepthRec(node.right);

        return Math.max(leftDepth, rightDepth) + 1;
    }

    // Calculate maximum breadth (width)
    public int getMaxBreadth() {

        if (root == null) {
            return 0;
        }

        Queue<Node> queue = new LinkedList<>();
        queue.add(root);
        int maxBreadth = 0;

        while (!queue.isEmpty()) {
            int levelSize = queue.size();  // Number of nodes at current level
            maxBreadth = Math.max(maxBreadth, levelSize);

            for (int i = 0; i < levelSize; i++) {
                Node current = queue.poll();

                if (current.left != null) {
                    queue.add(current.left);
                }
                if (current.right != null) {
                    queue.add(current.right);
                }
            }
        }

        return maxBreadth;
    }

    public int kthSmallest(Node root, int k) {
        Stack<Node> stack = new Stack<>();

        while (true) {
            while (root != null) {
                stack.push(root);
                root = root.left;
            }

            root = stack.pop();
            k--;
            if (k == 0) {
                return root.data;
            }
            root = root.right;
        }
    }


    public Node invertTree(Node root) {
        if (root == null) {
            return null;
        }
        // Swap the left and right subtrees
        Node left = invertTree(root.left);
        Node right = invertTree(root.right);
        root.left = right;
        root.right = left;
        return root;
    }

}
