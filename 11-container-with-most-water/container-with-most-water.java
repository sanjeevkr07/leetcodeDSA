class Solution {
    public int maxArea(int[] height) {
        int l = 0 ; int r = height.length -1; int volume = 0;

        while(l<r){
            int leftHeight = height[l];
            int rightHeight = height[r];
            int prod = Math.min(leftHeight,rightHeight) * (r-l);
            System.out.println(prod);
            volume = Math.max(volume,prod);
            if(leftHeight < rightHeight) l++;
            else r--;
        }

        return volume;
    }
}