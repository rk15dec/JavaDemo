package org.example.array;

public class RepeatAndMissingNumber {
    public static void main(String[] args) {

        int[] arr = {1, 2, 2, 4, 5};
        findRepeatAndMissingNumber(arr);
    }

    private static void findRepeatAndMissingNumber(int[] arr) {

        for(int i = 0 ; i < arr.length ; i++){
            int abs_index = Math.abs(arr[i]);

            if(arr[abs_index-1] > 0){
                arr[abs_index-1] = -arr[abs_index-1];
            }else{
                System.out.println("Repeating number is : " + abs_index);
            }
        }

        for(int i = 0 ; i < arr.length ; i++){
            if(arr[i] > 0){
                System.out.println("Missing number is : " + (i+1));
            }

        }
    }
}
