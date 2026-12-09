class Solution {
    public boolean isAnagram(String s, String t) {
        if(s.length() != t.length()) return false;
        int[] alphabets = new int[26];
        for(int i = 0 ; i < s.length() ; i++){
            int indx1 = s.charAt(i) - 'a';
            int indx2 = t.charAt(i) - 'a';

            alphabets[indx1]++;
            alphabets[indx2]--;
        }

        for(int i:alphabets){
            if(i != 0) return false;
        }

        return true;
    }
}