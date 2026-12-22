class Solution {
    public long dividePlayers(int[] skill) {
        int n = skill.length;
        if(n == 2) return skill[0]*skill[1];
        Arrays.sort(skill);
        int l = 0 ; int r = n - 1;

        long totalChemistry = 0 ;
        while(l < r){
            long chemistry = (long) skill[l]*skill[r];
            // System.out.println("totalChemistry:"+totalChemistry +" chemistry:"+chemistry);
            if(totalChemistry !=0 && skill[l-1]+skill[r+1] != skill[l] + skill[r] ) return -1;
            totalChemistry += chemistry;
            l++;r--;
            // System.out.println("totalChemistry:"+totalChemistry);

        }
        return totalChemistry;
    }
}
// 1,2,3,3,4,5

// 5
// true && 5


