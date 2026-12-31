class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        /*HashMap frequency based*/
        HashMap<Integer, Integer> map_freq = new HashMap<>();
        for(int i:nums)
        {
            map_freq.put(i,map_freq.getOrDefault(i,0)+1);
        }
        List<int[]> list = new ArrayList<>();
        for(Map.Entry<Integer,Integer> entry:map_freq.entrySet())
        {
            list.add(new int[]{entry.getValue(),entry.getKey()});
        }
        list.sort((a,b)->b[0]-a[0]);

        int res[]=new int[k];
        for(int i=0;i<k;i++)
            res[i]=list.get(i)[1];
        return res;

    }
}
