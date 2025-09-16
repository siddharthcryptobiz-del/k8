package com.study.k8.practise.dsa.colllection.impl;

// TreeNode class

// BinaryTree class with insertion
public class BinaryTree {
    TreeNode root;

    // Insert method
    public void insert(int key) {
        root = insertRec(root, key);
    }

    // Recursive insertion method
    private TreeNode insertRec(TreeNode root, int key) {
        if (root == null) {
            root = new TreeNode(key);
            return root;
        }

            if (key < root.data)
            root.left = insertRec(root.left, key);
        else if (key > root.data)
            root.right = insertRec(root.right, key);

        return root;
    }

    // Inorder traversal (to test insertion)
    public void inorder() {
        inorderRec(root);
        System.out.println();
    }

    private void inorderRec(TreeNode root) {
        if (root != null) {
            inorderRec(root.left);
            System.out.print(root.data + " ");
            inorderRec(root.right);
        }
    }

    // Main method for testing
    public static void main(String[] args) {
        BinaryTree tree = new BinaryTree();

        tree.insert(50);
        tree.insert(30);
        tree.insert(20);
        tree.insert(40);
        tree.insert(70);
        tree.insert(60);
        tree.insert(80);

        // Print inorder traversal
        tree.inorder();
    }


    static class TreeNode {
        int data;
        TreeNode left;
        TreeNode right;

        public TreeNode(int item) {
            data = item;
            left = right = null;
        }
    }
}
