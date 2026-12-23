class Solution {
    public long countFairPairs(int[] nums, int lower, int upper) {

        Arrays.sort(nums);
        int n = nums.length;
        long upperCount = pairsWithInLimit(upper,nums);
        long lowerCount = pairsWithInLimit(lower -1 , nums);
        
        return upperCount - lowerCount ;

    }

    private long pairsWithInLimit(int limit , int[] nums){
        
        long count = 0;
        int l = 0, r = nums.length - 1;

        while(l < r){
            int sum = nums[l]+nums[r];
            if(sum > limit) r--;
            else{
                count += r - l;
                l++;
            }
        }
        return count;
    }
}
        


   
    