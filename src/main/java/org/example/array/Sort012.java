package org.example.array;

public class Sort012 {
    public static void main(String[] args) {

        int[] arr = {0, 1, 2, 0, 1, 2, 1, 0};
        sort012(arr);
        for (int num : arr) {
            System.out.print(num + " ");
        }
    }

    private static void sort012(int[] arr) {
        int low = 0, mid = 0, high = arr.length - 1;
        
        while(mid <= high){
            
            if(arr[mid] == 0){
                if(arr[low] != arr[mid]){
                    int temp = arr[low];
                    arr[low] = arr[mid];
                    arr[mid] = temp;
                }
                low++;
                mid++;
            } else if (arr[mid] == 1) {
                mid++;
            } else if (arr[mid] == 2) {
                if(arr[mid] != arr[high]){
                    int temp = arr[mid];
                    arr[mid] = arr[high];
                    arr[high] = temp;
                }
                high--;
            }
        }
    }
}
