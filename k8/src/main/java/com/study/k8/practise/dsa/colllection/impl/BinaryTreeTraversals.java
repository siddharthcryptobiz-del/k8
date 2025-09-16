package com.study.k8.practise.dsa.colllection.impl;

import java.util.*;
import java.util.LinkedList;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

class TreeNode {
    int value;
    TreeNode left, right;

    TreeNode(int val) {
        this.value = val;
        left = right = null;
    }
}

public class BinaryTreeTraversals {

    // In-order Traversal: Left → Root → Right
    public static void inOrder(TreeNode node) {
        if (node == null) return;
        inOrder(node.left);
        System.out.print(node.value + " ");
        inOrder(node.right);
    }

    // Pre-order Traversal: Root → Left → Right
    public static void preOrder(TreeNode node) {
        if (node == null) return;
        System.out.print(node.value + " ");
        preOrder(node.left);
        preOrder(node.right);
    }

    // Post-order Traversal: Left → Right → Root
    public static void postOrder(TreeNode node) {
        if (node == null) return;
        postOrder(node.left);
        postOrder(node.right);
        System.out.print(node.value + " ");
    }

    // Level-order Traversal (Breadth-First Search)
    public static void levelOrder(TreeNode root) {
        if (root == null) return;
        Queue<TreeNode> queue = new LinkedList<>();
        queue.offer(root);

        while (!queue.isEmpty()) {
            TreeNode current = queue.poll();
            System.out.print(current.value + " ");

            if (current.left != null) queue.offer(current.left);
            if (current.right != null) queue.offer(current.right);
        }
    }

    public static void main(String[] args) {
        // Create the binary tree:
        //        1
        //       / \
        //      2   3
        //     / \   \
        //    4   5   6

        TreeNode root = new TreeNode(1);
        root.left = new TreeNode(2);
        root.right = new TreeNode(3);
        root.left.left = new TreeNode(4);
        root.left.right = new TreeNode(5);
        root.right.right = new TreeNode(6);
        root.left.left.left = new TreeNode(7);
        root.left.left.right = new TreeNode(8);

//        System.out.print("In-order Traversal: ");
//        inOrder(root);       // Output: 4 2 5 1 3 6
//        System.out.println();

//        System.out.print("Pre-order Traversal: ");
//        preOrder(root);      // Output: 1 2 4 5 3 6
//        System.out.println();

//        System.out.print("Post-order Traversal: ");
//        postOrder(root);     // Output: 4 5 2 6 3 1
//        System.out.println();
//
        System.out.print("Level-order Traversal: ");
        levelOrder(root);    // Output: 1 2 3 4 5 6
    }
}
