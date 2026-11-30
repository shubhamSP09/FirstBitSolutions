package LinkedList.DoublyLinkedList;

import LinkedList.SinglyLinkedList.MySinglyLinkedList;

public class MyDoublyLinkedList extends MySinglyLinkedList {
    Node start;

    public void insertAtBeginning (int data) {
        Node temp = new Node(data);
        if(start == null) {
            start = temp;
            System.out.println("Node inserted!!!!");
            return;
        }
        temp.next = start;
        start.prev = temp;
        start = temp;
        System.out.println("Node inserted!!!!");
    }

    public void insertAtEnd(int data) {
        Node temp = new Node(data);
        if(start == null) {
            start = temp;
            System.out.println("Node inserted!!!!");
            return;
        }
        Node itr = start;
        while(itr.next != null) {
            itr = itr.next;
        }
        temp.prev = itr;
        itr.next = temp;
        System.out.println("Node inserted!!!!");
    }

    public void displayReverse() {
        if(start == null){
            System.out.println("Empty set!!!");
            return;
        }

        Node itr = start;

        while (itr.next != null) {
            itr = itr.next;
        }

        System.out.print("null ->");
        while (itr != null){
            System.out.print(itr.data + " -> ");
            itr = itr.prev;
        }

        System.out.println("null");
    }

    public void removeFromBeginning (){
        if(start == null) {
            System.out.println("Empty list");
            return;
        }
        start = start.next;
        if(start != null) {
            start.prev = null;
        }
    }

    public void removeFromEnd () {
        if(start == null){
            System.out.println("Empty set!!!");
            return;
        }

        if(start.next == null){
            start = null;
            return;
        }
        Node itr = start;

        while (itr.next.next != null) {
            itr = itr.next;
        }

        itr.next = null;
        System.out.println("Node deleted!!!!");
    }


}


