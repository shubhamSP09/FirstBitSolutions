package Searching;

public class BianarySearch {
    static int bianarySearch(int[] arr, int el) {
        int left = 0;
        int right = arr.length - 1;

        while (left <= right) {
            int mid = (left + right) / 2;
            if(arr[mid] == el) {
                return mid;
            } else if(el < arr[mid]){
                right = mid - 1;
            }else {
                left = mid + 1;
            }
        }
        return -1;
    }
    static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5, 6, 7, 8, 9};
        int el = 3;
        int index = BianarySearch.bianarySearch(arr, el);
        if(index != -1) {
            System.out.println("Element found at index: " + index);
        } else {
            System.out.println("Element not found!!!!");
        }
    }
}

