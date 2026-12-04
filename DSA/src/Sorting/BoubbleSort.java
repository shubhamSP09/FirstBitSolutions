package Sorting;

public class BoubbleSort {
    public static void boubbleSort (int[] arr){
        for(int i = 0; i < arr.length - 1; i++) {
            int swap = 0;
            for(int j = 0 ; j < arr.length- i - 1; j++){
                if (arr[j] > arr[j + 1]) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                    swap = 1;
                }
            }
            if(swap == 0) {
                return;
            }
        }
    }
    public static void display(int[] arr) {
        for(int i = 0; 0 < arr.length; i++){
            System.out.print(arr[i] + " ");
        }
    }


    static void main(String[] args) {
        int[] arr = {20, 59, 38, 60, 20};
        System.out.println("Before sort");
        BoubbleSort.display(arr);
        BoubbleSort.boubbleSort(arr);
        BoubbleSort.display(arr);

    }
}
