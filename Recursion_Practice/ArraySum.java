public class ArraySum {
    public static void main(String[] args) {
        int[] nums = new int[]{5,7,0,-3,76,10,12};
        System.out.println(sum(nums, 0));
    }
    static int sum(int[] nums,int index){
        if(index==nums.length){
            return 0;
        }
        return nums[index] + sum(nums, index+1);
    }
}
