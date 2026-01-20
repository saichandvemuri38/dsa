package com.java.lambda;

public class LL {
    static class MyLinkedList {
        class ListNode {
            int value;
            ListNode next;

            ListNode(int value) {
                this.value = value;
            }
        }

        public static void main(String[] args) {
            MyLinkedList myLinkedList = new MyLinkedList();
//            myLinkedList.addAtHead(1);
//            myLinkedList.addAtTail(3);
            myLinkedList.addAtIndex(1, 10);    // linked list becomes 1->2->3
//            myLinkedList.addAtIndex(0, 20);
            System.out.println(myLinkedList.get(0));             // return 2
//            myLinkedList.deleteAtIndex(1);    // now the linked list is 1->3
//            myLinkedList.get(1);              // return 3
        }

        public ListNode head;

        public MyLinkedList() {

        }

        public int get(int index) {
            if(head == null) {
                return -1;
            }
            ListNode curr = head;
            while(index-1 > 0 && curr.next != null) {
                curr = curr.next;
                index--;
            }
            if(curr == null) {
                return -1;
            }
            return index > 0 ? -1: curr.value;
        }

        public void addAtHead(int val) {
            ListNode node = new ListNode(val);
            if (head == null) {
                head = node;
            } else {
                node.next = head;
                head = node;
            }
        }

        public void addAtTail(int val) {
            ListNode node = new ListNode(val);
            if (head == null) {
                head = node;
            } else {
                ListNode curr = head;
                while (curr.next != null) {
                    curr = curr.next;
                }
                curr.next = node;
            }
        }

        public void addAtIndex(int index, int val) {
            if(head == null && index == 0) {
                addAtHead(val);
            }else if(head != null) {
                ListNode curr = head;
                ListNode node = new ListNode(val);
                if (index == 0) {
                    node.next = head;
                    head = node;
                    return;
                }
                int count = 0;
                while (count < index-1 && curr.next != null) {
                    curr = curr.next;
                    count++;
                }

                node.next = curr.next;
                curr.next = node;
            }
        }

        public void deleteAtIndex(int index) {
            if (index == 0) {
                head = head.next;
                return;
            }
            ListNode curr = head;

            while (index-1 > 0 && curr.next != null) {
                curr = curr.next;
                index--;
            }
            if (curr.next == null) {
                return;
            }
            curr.next = curr.next.next;
        }
    }
}
