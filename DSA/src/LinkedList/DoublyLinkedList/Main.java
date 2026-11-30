package LinkedList.DoublyLinkedList;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
       MyDoublyLinkedList list = new MyDoublyLinkedList();
        Scanner sc = new Scanner(System.in);
        int choice;

        do{
            System.out.println("\nMenu Driven---------------------");
            System.out.println("1.Insert At Beginning");
            System.out.println("2.Insert at End");
            System.out.println("3.Disply");
            System.out.println("4.Display Reverse");
            System.out.println("5.Remove From Beginning");
            System.out.println("6.Remove From End");
            System.out.println("7.Exit");
            System.out.println("--------------------------------");
            System.out.println("");
            System.out.println("Enter Your Choice:");
            choice = sc.nextInt();

            switch (choice) {
                case 1: {
                    System.out.println("Enter a value: ");
                    int data = sc.nextInt();
                    list.insertAtBeginning(data);
                    break;
                }
                case 2: {
                    System.out.println("Enter a value: ");
                    int data = sc.nextInt();
                    list.insertAtEnd(data);
                    break;
                }
                case 3: {
                    list.display();
                    break;
                }
                case 4: {
                    list.displayReverse();
                    break;
                }
                case 5: {
                    list.removeFromBeginning();
                    break;
                }
                case 6: {
                    list.removeFromEnd();
                    break;
                }
                case 7: {
                    System.out.println("Enter a value: ");
                    int data = sc.nextInt();
                    list.search(data);
                    break;
                }
                case 8: {
                    System.out.println("Enter a value: ");
                    int position = sc.nextInt();
                    list.getAtPosition(position);
                    break;
                }
                case 9: {
                    return;
                }
                default: {
                    System.out.println("Invalid choice!!!");
                }
            }
        }while (choice != 9);
    }
}
