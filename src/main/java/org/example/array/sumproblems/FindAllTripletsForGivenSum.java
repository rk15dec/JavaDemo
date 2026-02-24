package org.example.array.sumproblems;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class FindAllTripletsForGivenSum {
    public static void main(String[] args) {

        int[] arr = {1, 2, 3, 4, 5, 6, 7, 8, 9};
        int target = 10;
        findTriplets(arr, target);
    }

    private static void findTriplets(int[] arr, int target) {
        Set<List<Integer>> ans = new HashSet<>();
        Arrays.sort(arr);

        for(int i = 0 ; i < arr.length-2 ; i++){
            int left = i + 1;
            int right = arr.length - 1;

            while (left < right){
                int sum = arr[i] + arr[left] + arr[right];

                if(sum == target){
                    ans.add(Arrays.asList(arr[i], arr[left], arr[right]));
                    left++;
                    right--;
                }else if(sum < target){
                    left++;
                }else {
                    right --;
                }
            }
        }
        System.out.println(ans);
    }
}
