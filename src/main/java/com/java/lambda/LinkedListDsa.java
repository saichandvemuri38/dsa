package com.java.lambda;

import java.util.HashSet;

public class LinkedListDsa {
    class ListNode {
        public int val;
        public ListNode next = null;

        public ListNode(int val) {
            this.val = val;
        }
    }

    public static void main(String[] args) {
        LinkedListDsa linkedList = new LinkedListDsa();
//        linkedList.insertListNode(0);
        linkedList.insertListNode(1);
        linkedList.insertListNode(2);
        linkedList.insertListNode(3);
        linkedList.insertListNode(4);
        linkedList.insertListNode(5);
        linkedList.insertListNode(6);
        linkedList.insertListNode(7);
        linkedList.insertListNode(8);
        ListNode test = linkedList.reverseBetween(linkedList.head, 1, 2);
        while (test != null) {
            System.out.println(test.val);
            test = test.next;
        }

    }

    public ListNode head;

    public void insertListNode(int val) {
        ListNode new_ListNode = new ListNode(val);
        if (head == null) {
            head = new_ListNode;
        } else {
            ListNode curr = head;
            while (curr.next != null) {
                curr = curr.next;
            }
            curr.next = new_ListNode;
            System.out.println(head);
        }
    }

    public ListNode getIntersectionListNode(ListNode headA, ListNode headB) {
        int sizeA = size(headA);
        int sizeB = size(headB);
        if (sizeA > sizeB) {
            int diff = sizeA - sizeB;
            while (diff > 0) {
                headA = headA.next;
                diff--;
            }
        } else if (sizeA < sizeB) {
            int diff = sizeB - sizeA;
            while (diff > 0) {
                headB = headB.next;
                diff--;
            }
        }
        ListNode curr = headA;
        ListNode currB = headB;
        while ((curr != null && currB != null) && (curr != currB)) {
            curr = curr.next;
            currB = currB.next;
        }
        return curr;
    }

    public int size(ListNode head) {
        if (head == null) {
            return 0;
        }
        int count = 0;
        ListNode curr = head;
        while (curr != null) {
            curr = curr.next;
            count++;
        }
        return count;
    }

    public int size = 0;

    public ListNode reverse(ListNode head) {
        ListNode prev = null;
        while (head != null) {
            ListNode next = head.next;
            head.next = prev;
            prev = head;
            head = next;
            size++;
        }
        return prev;
    }

    public ListNode removeNthFromEnd(ListNode head, int n) {
        ListNode dummy = new ListNode(0);
        dummy.next = head;
        if (head == null) {
            return null;
        }
        ListNode slow = dummy;
        ListNode fast = dummy;
        for (int i = 0; i <= n; i++) {
            fast = fast.next;
        }
        while (fast != null) {
            fast = fast.next;
            slow = slow.next;
        }
        slow.next = slow.next.next;
        return dummy.next;
    }

    public ListNode deleteDuplicates(ListNode head) {
        if (head == null) return head;
        ListNode dummy = new ListNode(0);
        dummy.next = head;
        ListNode prev = dummy;
        while (head != null) {
            if (head.next != null && (head.val == head.next.val)) {
                while (head.next != null && head.val == head.next.val) {
                    head = head.next;
                }
                prev.next = head.next;
            } else {
                prev = prev.next;
            }
            head = head.next;
        }
        return dummy.next;
    }

    public ListNode swapPairs(ListNode head) {
        ListNode dummy = new ListNode(0);
        dummy.next = head;
        ListNode prev = dummy;
        while (prev.next != null && prev.next.next != null) {
            ListNode swap1 = prev.next;
            ListNode swap2 = prev.next.next;
            swap1.next = swap2.next;
            swap2.next = swap1;
            prev.next = swap2;
            prev = swap1;
        }
        return dummy.next;
    }

    public ListNode partition(ListNode head, int x) {
        ListNode small = new ListNode(0);
        ListNode big = new ListNode(0);
        ListNode smallHead = small;
        ListNode bigHead = big;
        while (head != null) {
            if (head.val < x) {
                smallHead.next = head;
                smallHead = smallHead.next;
            } else {
                bigHead.next = head;
                bigHead = bigHead.next;
            }
            head = head.next;
        }
        bigHead.next = null;
        smallHead.next = big.next;
        return small.next;
    }

    public ListNode rotateRight(ListNode head, int k) {
        if (head == null || head.next == null) return head;
        ListNode curr = head;
        while (curr.next != null) {
            curr = curr.next;
        }
        curr.next = head;
        ListNode tail = curr;
//        ListNode newHead = head;
        for (int i = 0; i < k; i++) {
            tail = tail.next;
        }
        ListNode newHead = tail.next;
        tail.next = null;
        return newHead;
    }

    public boolean isPalindrome(ListNode head) {
        if (head == null || head.next == null) return true;
        ListNode slow = head;
        ListNode fast = head;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }
        ListNode L = head;
        ListNode R = reverse(slow);
        while (L != null && R != null) {
            if (L.val != R.val) {
                return false;
            }
            L = L.next;
            R = R.next;
        }
        return true;
    }

    public ListNode middleNode(ListNode head) {
        ListNode slow = head;
        ListNode fast = head;
        while(fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }
        return slow;

    }

    public boolean isHappy(int n) {
        if(n==1) return true;
        int sum = 0;
        while(n > 0){
            int remainder = n%10;
            sum += remainder*remainder;
            n = n/10;
        }
        return isHappy(sum);
    }

    public boolean hasCycle(ListNode head) {
        ListNode slow = head;
        ListNode fast = head;
        while (fast != null && fast.next != null) {
            if(fast == slow) {
                return true;
            }
            fast = fast.next.next;
            slow = slow.next;
        }
        return false;

    }

    public ListNode reverseBetween(ListNode head, int left, int right) {
        if (head == null || left == right) return head;

        ListNode dummy = new ListNode(0);
        dummy.next = head;
        ListNode prev = dummy;

        // 1️⃣ Move `prev` to the node before `left`
        for (int i = 1; i < left; i++) {
            prev = prev.next;
        }

        // 2️⃣ Start reversing from `curr`
        ListNode curr = prev.next;
        ListNode next = null;
        ListNode prevNode = null;

        // 3️⃣ Reverse between left and right
        for (int i = 0; i < right - left + 1; i++) {
            next = curr.next;
            curr.next = prevNode;
            prevNode = curr;
            curr = next;
        }

        // 4️⃣ Connect the reversed sublist
        prev.next.next = curr;  // tail of reversed part connects to rest
        prev.next = prevNode;   // connect previous part to head of reversed part

        return dummy.next;
    }
}
