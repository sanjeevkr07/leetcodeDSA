class Solution {
    public int numRescueBoats(int[] people, int limit) {
        
        int n = people.length;
        if(n == 1) return 1;
        Arrays.sort(people);
        int count = 0 ;
        int l = 0; int r = n-1;

        while(l <= r){
            int sum = people[l] + people[r];
            if(sum <= limit){
                l++;r--;
            }
            else r--;
            count++;
        }
        return count;

    }
}
// [1,2,4,5] 6
// [1,2,2,3] 3
