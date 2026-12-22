class Solution {
    public int minimumDeletions(int[] nums) {
        if(nums.length == 1){
            return 1;
        }
        int n = nums.length;
        int c1 = 0;
        int c2 = 0;
        int min1 = nums[0];
        int max1 = nums[0];
        for(int i = 1; i < n; i++){
            if(nums[i] <  min1){
                min1 = nums[i];
                c1 = i;
            }
            if(nums[i] > max1){
                max1 = nums[i];
                c2 = i;
            }
        }

        int left = Math.min(c1,c2);
        int right = Math.max(c1, c2);

        int op1 = right + 1;

        int op2 = n - left;

        int op3 = (left+1) + (n-right);

        return Math.min(op2,Math.min(op1,op3));
    }
}