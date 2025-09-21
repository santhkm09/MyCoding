package problems.coding.leetcode.arrays;

public class ContainerWithMostWater {
    static int maxArea(int[] height){
        int left=0;
        int right=height.length-1;
        int maxarea=0;
        while (left<right){
            int width= right-left;
            int h= Math.min(height[left], height[right]);
            // Calculate the current area
            int area= width * h;
            // Update maxArea if this area is larger
            maxarea=Math.max(maxarea, area);
            // Move the pointer pointing to the shorter line
            if (height[left] < height[right]) {
                left++;
            } else {
                right--;
            }

        }
        return maxarea;
    }

    public static void main(String[] args) {
        int[] h= {1,8,6,2,5,4,8,3,7};
        System.out.println(maxArea(h));
    }
}
