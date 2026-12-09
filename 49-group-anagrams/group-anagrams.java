    class Solution {
        public List<List<String>> groupAnagrams(String[] strs) {
            HashMap<String,List<String>> mp = new HashMap<>();

            for(String s: strs){
                char[] str = s.toCharArray();
                Arrays.sort(str);
                String label = new String(str);

                mp.computeIfAbsent(label, k -> new ArrayList<>()).add(s);
                
            }
            return new ArrayList<>(mp.values());
        }
    }