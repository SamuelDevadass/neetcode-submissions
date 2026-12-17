class Solution {
    public boolean isAnagram(String s, String t) {
        HashMap <Character, Integer> map = new HashMap<>();
        boolean flag = true;
        if(s.length()!=t.length())
            return false;
        for(int i = 0;i<s.length();i++)
        {
            char ch = s.charAt(i);
            char c= t.charAt(i);
            map.put(ch, map.getOrDefault(ch,0)+1);
            map.put(c, map.getOrDefault(c,0)-1);
        }

        for (int m:map.values())
        {
            if(m!=0)
            {
                flag = false;
                break;
            }
        }
        return flag;
    }
}
