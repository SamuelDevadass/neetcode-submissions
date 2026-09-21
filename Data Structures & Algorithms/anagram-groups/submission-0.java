class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String,List<String>> ans = new HashMap<>();
    for(String s:strs ) 
    {
        char [] ch = s.toCharArray();
        Arrays.sort(ch );
        String s_sorted = new String (ch );
        ans.putIfAbsent(s_sorted, new ArrayList<>());
        ans.get(s_sorted).add(s );
    }
      
      return new ArrayList(ans.values());
    }
}
