class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        /*HashMap frequency based*/

        /*changed to store as key, freq*/
        HashMap<Integer, Integer> map_freq = new HashMap<>();
        for(int i:nums)
        {
            map_freq.put(i,map_freq.getOrDefault(i,0)+1);
        }
        List<int[]> list = new ArrayList<>();
        for(Map.Entry<Integer,Integer> entry:map_freq.entrySet())
        {
            list.add(new int[]{entry.getKey(),entry.getValue()});
        }
        list.sort((a,b)->b[1]-a[1]);

        int res[]=new int[k];
        for(int i=0;i<k;i++)
            res[i]=list.get(i)[0];
        return res;

    }
}
