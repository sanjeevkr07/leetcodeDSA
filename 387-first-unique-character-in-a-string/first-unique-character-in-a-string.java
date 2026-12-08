class Solution {
    public int firstUniqChar(String s) {
        int[] visited = new int[26];
        char[] str = s.toCharArray();
        for(char c : str){
            int indx = c - 0 -97;
            visited[indx]++;
        }

        for(int i = 0 ; i < s.length() ; i++){
            int indx = s.charAt(i) - 0 - 97;
            if(visited[indx] == 1) return i;

        }

        return -1;
    }
}