package org.example.array;

public class ContainerWithMostWater {
    public static void main(String[] args) {
        int[] height = {1, 8, 6, 2, 5, 4, 8, 3, 7};
        int maxArea = findMaxArea(height);
        System.out.println("Maximum area of water that can be contained: " + maxArea);
    }

    private static int findMaxArea(int[] height) {
        int left = 0;
        int right = height.length -1;
        int water = 0;

        while (left < right){
            water = Math.max(water, Math.min(height[left], height[right]) * (right - left));
            if(height[left] > height[right]){
                right--;
            } else {
                left++;
            }
        }
        return water;
    }
}
