package Stack;

import java.util.Scanner;

class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter Stack Size: ");
        int size = sc.nextInt();

        MyStack stack = new MyStack(size);

        int choice;

        do {
            System.out.println("\nMenu Driven Stack---------------------");
            System.out.println("1. Push Element");
            System.out.println("2. Pop Element");
            System.out.println("3. Display All Elements");
            System.out.println("4. Check Whether Stack is Empty");
            System.out.println("5. Check Whether Stack is Full");
            System.out.println("6. Exit");
            System.out.println("---------------------------------------");

            System.out.println("Enter Your Choice:");
            choice = sc.nextInt();

            switch (choice) {

                case 1: {
                    System.out.println("Enter a number: ");
                    int el = sc.nextInt();

                    stack.push(el);
                    break;
                }

                case 2: {
                    stack.pop();
                    break;
                }

                case 3: {
                    stack.display();
                    break;
                }

                case 4: {
                    if(stack.isEmpty()) {
                        System.out.println("Stack is Empty!!!");
                    } else {
                        System.out.println("Stack is Not Empty!!!");
                    }
                    break;
                }

                case 5: {
                    if(stack.isFull()) {
                        System.out.println("Stack is Full!!!");
                    } else {
                        System.out.println("Stack is Not Full!!!");
                    }
                    break;
                }

                case 6: {
                    System.out.println("Exiting Program...");
                    break;
                }

                default: {
                    System.out.println("Invalid Choice!!!");
                }
            }

        } while(choice != 6);

        sc.close();
    }
}
