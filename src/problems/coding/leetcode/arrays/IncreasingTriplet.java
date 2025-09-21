package problems.coding.leetcode.arrays;

public class IncreasingTriplet {
    static boolean increasingTriplet(int[] nums){
        int first = Integer.MAX_VALUE;
        int second = Integer.MAX_VALUE;
        for(int num: nums){
            if(num<=first){
                first = num;
            }
            else if(num<=second){
                second = num;
            }
            else{
                return true;
            }
        }
        return false;
    }

    public static void main(String[] args) {
        int[] nums= {5, 4, 3, 2, 1,2,3};
        System.out.println(increasingTriplet(nums));
    }
}
