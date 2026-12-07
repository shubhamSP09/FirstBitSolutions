package Sorting;

public class SelectionSort {
    public static void selectionSort(int[] arr) {
        for(int i = 0; i < arr.length; i++) {
            for(int j = i; j < arr.length -1; i++) {
                int min = arr[i];
                int index = i;
                boolean swap = false;
                if (arr[index] > arr[j + 1]) {
                    min = arr[j + 1];
                    index = j + 1;
                    swap = true;
                }
                if(swap) {
                    int temp = min;
                    arr[i] =  
                }

            }
        }
    }
}
