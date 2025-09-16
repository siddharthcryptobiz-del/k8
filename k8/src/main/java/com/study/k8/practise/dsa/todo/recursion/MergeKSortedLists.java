package com.study.k8.practise.dsa.todo.recursion;

import java.util.PriorityQueue;

class ListNode {
    int val;
    ListNode next;
    ListNode(int x) { val = x; }
}

public class MergeKSortedLists {
    public ListNode mergeKLists(ListNode[] lists) {
        if (lists == null || lists.length == 0) return null;

        // Define a comparator for the priority queue
        PriorityQueue<ListNode> heap = new PriorityQueue<>((a, b) -> a.val - b.val);

        // Add the head of each non-null list to the heap
        for (ListNode node : lists) {
            if (node != null) {
                heap.add(node);
            }
        }

        // Create a dummy head for the result list
        ListNode dummy = new ListNode(0);
        ListNode current = dummy;

        // Merge the nodes
        while (!heap.isEmpty()) {
            ListNode node = heap.poll();
            current.next = node;
            current = current.next;
            if (node.next != null) {
                heap.add(node.next);
            }
        }

        return dummy.next;
    }
}
