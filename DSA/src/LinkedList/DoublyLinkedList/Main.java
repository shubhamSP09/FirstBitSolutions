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
            System.out.println("3.Insert At Postion");
            System.out.println("4.Sorted Insertion");
            System.out.println("5.Disply");
            System.out.println("6.Display Reverse");
            System.out.println("7.Remove From Beginning");
            System.out.println("8.Remove From End");
            System.out.println("9.Remove At Position");
            System.out.println("10.Search");
            System.out.println("11.Get At Position");
            System.out.println("12.Exit");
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
                    System.out.println("Enter a value: ");
                    int data = sc.nextInt();
                    System.out.println("Enter a positino: ");
                    int position = sc.nextInt();
                    list.insertAtPostion(data, position);
                    break;
                }
                case 4: {
                    System.out.println("Enter a value: ");
                    int data = sc.nextInt();
                    list.sortedInsertion(data);
                    break;
                }
                case 5: {
                    list.display();
                    break;
                }
                case 6: {
                    list.displayReverse();
                    break;
                }
                case 7: {
                    list.removeFromBeginning();
                    break;
                }
                case 8: {
                    list.removeFromEnd();
                    break;
                }
                case 9: {
                    System.out.println("Enter a positino: ");
                    int position = sc.nextInt();
                    list.removeAtPosition(position);
                    break;
                }
                case 10: {
                    System.out.println("Enter a value: ");
                    int data = sc.nextInt();
                    list.search(data);
                    break;
                }
                case 11: {
                    System.out.println("Enter a Position: ");
                    int position = sc.nextInt();
                    list.getAtPosition(position);
                    break;
                }
                case 12: {
                    return;
                }
                default: {
                    System.out.println("Invalid choice!!!");
                }
            }
        }while (choice != 12);
    }
}
