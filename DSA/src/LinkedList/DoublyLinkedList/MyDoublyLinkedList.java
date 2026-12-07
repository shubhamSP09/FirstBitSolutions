package LinkedList.DoublyLinkedList;

public class MyDoublyLinkedList {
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

    public Node mergeTwoLists(Node list1, Node list2) {
        Node itr = start;

        return list1;
    }

    public void insertAtPosition(int data, int position){
        if(position < 0) {
            System.out.println("Invalid Position");
            return;
        }
        if(position == 0){
            insertAtBeginning(data);
            return;
        }

        Node temp = new Node(data);
        Node itr = start;

        for(int i = 0; i < position - 1; i++){
            if(itr == null){
                System.out.println("Invalid Position");
                return;
            }
            itr = itr.next;
        }

        if(itr == null){
            System.out.println("Invalid Position");
            return;
        }

        temp.next = itr.next;
        temp.prev = itr;
        if(itr.next != null) {
            itr.next.prev = temp;
        }
        itr.next = temp;

        System.out.println("Node inserted!!!!");
    }

    public void sortedInsertion(int data) {

        if(start == null || data < start.data) {
            insertAtBeginning(data);
            return;
        }

        Node itr = start;
        int position = 1;

        while(itr.next != null && itr.next.data < data) {
            itr = itr.next;
            position++;
        }

        insertAtPosition(data, position);

    }

    public void display () {
        if(start == null) {
            System.out.println("Empty list");
            return;
        }

        Node itr = start;

        do{
            System.out.print(itr.data + "->");
            itr = itr.next;
        }while(itr != null);
        System.out.print("Null");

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

    public void search(int data){
        if(start == null) {
            System.out.println("Empty list");
            return;
        }
        Node itr = start;
        int idx = 0;

        while (itr != null){
            if(itr.data == data){
                System.out.println("Element found at " + idx);
                return;
            }
            itr = itr.next;
            idx++;
        }
        System.out.println("Element not found!!!!");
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

    public void removeAtPosition (int position) {
        if(start == null) {
            System.out.println("Empty list");
            return;
        }

        if(position < 0) {
            System.out.println("Invalid Position");
            return;
        }

        if(position == 0){
            removeFromBeginning();
            return;
        }

       Node itr = start;
        for(int i = 0; i < position - 1; i++){
            if(itr.next == null) {
                System.out.println("Invalid Position");
                return;
            }
            itr = itr.next;
        }
        if(itr.next == null) {
            System.out.println("Invalid Position");
            return;
        }

        Node deleteNode = itr.next;
        itr.next = deleteNode.next;
        if(deleteNode.next != null) {
            deleteNode.next.prev = itr;
        }
        System.out.println("Node deleted!!!!");
    }

    public void getAtPosition(int position){
        if(start == null) {
            System.out.println("Empty list");
            return;
        }

        if(position < 0) {
            System.out.println("Invalid Position");
            return;
        }

        Node itr = start;
        int idx = 0;
        while (itr != null && idx < position) {
            itr = itr.next;
            idx++;
        }
        if(itr == null) {
            System.out.println("Invalid Position");
            return;
        }
        System.out.println(itr.data);
    }

}


