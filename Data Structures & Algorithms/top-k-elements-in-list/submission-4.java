class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        /*using max heap*/
        HashMap<Integer,Integer> map_freq = new HashMap<>();
        for(int i:nums)
        {
            map_freq.put(i,map_freq.getOrDefault(i,0)+1);
        }
        PriorityQueue<int[]> max_heap = new PriorityQueue<>((a,b)->b[1]-a[1]);
        for(Map.Entry<Integer,Integer> entry:map_freq.entrySet())
        {
            max_heap.offer(new int[]{entry.getKey(),entry.getValue()});
            /*if(max_heap.size()>k)
                max_heap.poll();*/
        }

        int res[]=new int[k];
        for(int i=0;i<k;i++)
        {
            res[i]=max_heap.peek()[0];
            max_heap.poll();

        }
        return res;
    }
}
