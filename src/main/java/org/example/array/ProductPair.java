package org.example.array;

import java.util.HashSet;

//check if there exist a pair in an array whose product is equal to a given number
public class ProductPair {
    public static void main(String[] args) {

        int[] arr = {1, 2, 3, 4, 5};
        int target = 8;
        boolean result = findProductPair(arr, target);
        System.out.println("Is there a pair with product " + target + "? " + result);
    }

    private static boolean findProductPair(int[] arr, int val) {
        HashSet<Integer> s = new HashSet<>();

        for(int i = 0 ; i < arr.length ; i++){
            if(val % arr[i] == 0 && s.contains(val / arr[i])){
                return true;
            }
            s.add(arr[i]);
        }

        return false;
    }
}
