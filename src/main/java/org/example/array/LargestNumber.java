package org.example.array;

import java.util.Arrays;
import java.util.Comparator;

public class LargestNumber {
    public static void main(String[] args) {
        int[] nums = {3, 30, 34, 5, 9};
        String largestNumber = findLargestNumber(nums);
        System.out.println("Largest number formed by the array: "+largestNumber);
    }

    private static String findLargestNumber(int[] nums) {
        String[] strNums = new String[nums.length];
        for(int i = 0 ; i < nums.length ; i++){
            strNums[i] = String.valueOf(nums[i]);
        }

        Arrays.sort(strNums , (a,b) -> (b+a).compareTo(a+b));

        /*Arrays.sort(strNums, new Comparator<String>() {
            @Override
            public int compare(String a, String b) {
                String o1 = a + b;
                String o2 = b + a;
                return o2.compareTo(o1);
            }
        });*/

        if(strNums[0].equals("0")){
            return "0";
        }

        StringBuilder sb = new StringBuilder();
        for(String num : strNums){
            sb.append(num);
        }
        return sb.toString();
    }
}

