package Searching;

import javax.sound.sampled.Line;
import java.util.Scanner;

public class LinearSearch {
    public static int linearSearch(int[] arr, int data) {
        for(int i = 0; i < arr.length; i++) {
            if(arr[i] == data){
                return i;
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        int[] arr = {10, 20, 30, 40, 50, 60};
        Scanner sc = new Scanner(System.in);
        System.out.print("Element : ");
        int data = sc.nextInt();
        int idx = LinearSearch.linearSearch(arr, data);
        if(idx != -1) {
            System.out.println("Element found at index: " + idx);
        } else {
            System.out.println("Element not found!!!!!");
        }
    }
}
