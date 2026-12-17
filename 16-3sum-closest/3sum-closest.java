class Solution {
    public int threeSumClosest(int[] nums, int target) {
        int closest = Integer.MAX_VALUE; ; int closestSum = 0;
        Arrays.sort(nums);
        for(int i = 0 ; i < nums.length - 2 ; i++){
            if(i > 0 && nums[i] == nums[i-1]) continue ;
            int l = i+1; int r = nums.length -1;
            while(l < r){
                    int sum = nums[i] + nums[l] + nums[r];
                    int checkDiff = Math.abs(target - sum );
                    if(sum == target)  return sum ;
                    if( checkDiff < closest){
                        closest = checkDiff;
                        closestSum = sum;
                        
                    }
                    if(sum < target) {
                        l++;
                    }
                    else {
                        r--;
                    }
            }
        }
        return closestSum;
    }
}
