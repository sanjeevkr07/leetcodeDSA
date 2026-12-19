class Solution {

    public int minMoves(int[] nums) {
        int mini = Integer.MAX_VALUE;
        for(int i : nums){
            mini = Math.min(i,mini);
        }
        // System.out.println(mini);
        int minMoves = 0;
        for(int i:nums){
            minMoves+=i-mini;
        }
        
        return minMoves;
    }
}