class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        /*for i in strs
            sort each and put them in the same thing
            actual as key, sorted as value
        for i in sorted strs
            for j in sorted strs -- if i's value exists
            if i==j
                subgroup*/

        /*HashMap<sorted string,List>
        for i in strs
        convert i to CharArray and sort
        sorted_i as key, append value to Map!
        return list of values of map!
        */
        HashMap<String,List<String>> map = new HashMap<>();
        /*for(String i:strs)
        {
            char ch[] = i.toCharArray();
            Arrays.sort(ch);
            String ch_string = String.valueOf(ch); 
            if(map.containsKey(ch_string))
            {
                //map.set(ch,map.get(ch_string).add(i));
                map.get(ch_string).add(i);
            }
            else
            {
                ArrayList<String> list = new ArrayList<>();
                list.add(i);
                map.put(ch_string,list);
            }

        }
        ArrayList<List<String>> ans = new ArrayList<List<String>>();
        for(List<String> s:map.values())
        {
            ans.add(s);
        }
        return ans;*/
        for(String i:strs)
        {
            char ch[] = i.toCharArray();
            Arrays.sort(ch);
            String ch_string = String.valueOf(ch);
            
            map.computeIfAbsent(ch_string, k -> new ArrayList<>()).add(i);
        }
        return new ArrayList<>(map.values());

        
    }
}
