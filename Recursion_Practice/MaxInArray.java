public class MaxInArray {
    public static void main(String[] args) {
        int[] nums = new int[]{1,21,31,4,5,6};
        System.out.println(findMax(nums, 6));
        // System.out.println(nums.length);
        
    }
    static int findMax(int[] nums,int n){
        if(n==1){
            return nums[0];
        }
        int max = Math.max(nums[n-1],findMax(nums, n-1));

        return max;
    }
}
