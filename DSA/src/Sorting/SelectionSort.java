package Sorting;

public class SelectionSort {
    public static void selectionSort(int[] arr) {
        for( int i  = 0; i < arr.length - 1; i++) {
//            int min = arr[i];
            int idx = i;
            boolean swap = false;
            for(int j = i + 1; j < arr.length; j++) {
                if(arr[idx] > arr[j]){
//                    min = arr[j];
                    idx = j;
                    swap = true;
                }
            }


            if(swap) {
                int temp = arr[i];
                arr[i] = arr[idx];
                arr[idx] = temp;
            }
        }
    }

    static void main(String[] args) {
        int[] arr = {70, 92, 10, 25, 43, 6};
        SelectionSort.selectionSort(arr);
        for(int i = 0; i < arr.length; i++){
            System.out.println(arr[i] + " ");
        }
    }
}
