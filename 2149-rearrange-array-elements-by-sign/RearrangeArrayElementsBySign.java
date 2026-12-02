class Solution {
    public int[] rearrangeArray(int[] nums) {
        int positive[] = new int[nums.length/2];
        int negetive[] = new int[nums.length/2];
        int posIdx = 0;
        int negIdx = 0;
        for(int i = 0 ; i < nums.length; i++){
            if(nums[i] > 0)positive[posIdx++] = nums[i];
            else negetive[negIdx++] = nums[i];
        }
        posIdx = 0 ;
        negIdx = 0 ;

        for(int i = 0 ; i < nums.length; i++){
            if(i % 2 == 0)nums[i] = positive[posIdx++] ;
            else nums[i] = negetive[negIdx++];
        }
        return nums;
    }
}