package org.example.array;

public class RemoveDuplicatesFromSortedArray {
    public static void main(String[] args) {

        int[] arr = {1, 1, 2, 3, 3, 4, 5, 5};
        int newLength = removeDuplicates(arr);
        System.out.println("New length of the array: " + newLength);
        System.out.print("Array after removing duplicates: ");
        for (int i = 0; i < newLength; i++) {
            System.out.print(arr[i] + " ");
        }
    }

    private static int removeDuplicates(int[] arr) {

        if(arr == null || arr.length == 0){
            return 0;
        }
        int start = 1;

        for(int i = 1 ; i < arr.length ; i++){
            if(arr[i] != arr[i-1]){
                arr[start] = arr[i];
                start++;
            }
        }

        return start;
    }
}

/*
Dry Run:

Input:
arr = {1, 1, 2, 3, 3, 4, 5, 5}

Initial:
start = 1

Loop starts from i = 1

--------------------------------------------------
i = 1
arr[i] = 1
arr[i-1] = 1
Same → do nothing
start = 1

--------------------------------------------------
i = 2
arr[i] = 2
arr[i-1] = 1
Different → arr[start] = arr[i]
arr[1] = 2
start++ → start = 2

Array becomes:
{1, 2, 2, 3, 3, 4, 5, 5}

--------------------------------------------------
i = 3
arr[i] = 3
arr[i-1] = 2
Different → arr[start] = arr[i]
arr[2] = 3
start++ → start = 3

Array becomes:
{1, 2, 3, 3, 3, 4, 5, 5}

--------------------------------------------------
i = 4
arr[i] = 3
arr[i-1] = 3
Same → do nothing
start = 3

--------------------------------------------------
i = 5
arr[i] = 4
arr[i-1] = 3
Different → arr[start] = arr[i]
arr[3] = 4
start++ → start = 4

Array becomes:
{1, 2, 3, 4, 3, 4, 5, 5}

--------------------------------------------------
i = 6
arr[i] = 5
arr[i-1] = 4
Different → arr[start] = arr[i]
arr[4] = 5
start++ → start = 5

Array becomes:
{1, 2, 3, 4, 5, 4, 5, 5}

--------------------------------------------------
i = 7
arr[i] = 5
arr[i-1] = 5
Same → do nothing
start = 5

--------------------------------------------------

Final:
start = 5

First 5 elements are unique:
{1, 2, 3, 4, 5}

Return value = 5
*/
