class Solution {
    public boolean hasDuplicate(int[] nums) {
        HashSet<Integer> set = new HashSet<Integer>();
        boolean flag = false;
        for(int i:nums)
        {
            if(!set.contains(i))
            {
                set.add(i);
            }
            else
            {
                flag = true;
                break;
            }
        }
        return flag;
    }
}