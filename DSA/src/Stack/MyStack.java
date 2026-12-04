package Stack;

public class MyStack {

    int arr[];
    int size;
    int top;

    MyStack(int size) {
        this.size = size;
        this.arr = new int[size];
        top = -1;
    }

    public boolean isEmpty() {
        if(top == -1) {
            return true;
        }else {
            return false;
        }
    }

    public boolean isFull(){
        if(top == size - 1) {
            return true;
        } else {
            return false;
        }
    }

    public void push(int data) {
        if(isFull()) {
            System.out.println("Stack is full");
            return;
        }

        arr[++top] = data;
        System.out.println("Data Insertesd!!!!");
    }

    public void display() {
        if(isEmpty()) {
            System.out.println("Stack is emplat!!!");
            return;
        }

        for(int i = top; i >= 0; i--) {
            System.out.println("\t " + arr[i]);
        }
    }

    public  void pop() {
        if(isEmpty()) {
            System.out.println("Stack is empty!!!!");
        }

        int x = arr[top];
        top--;
        System.out.println(x + " id deleted!!!");
    }
}
