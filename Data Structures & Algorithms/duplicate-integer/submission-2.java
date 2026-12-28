class Solution {
    public boolean hasDuplicate(int[] nums) {
        HashSet<Integer> my_set  = new HashSet<>();
        boolean flag = false;
        for(int i:nums)
        {
            if(my_set.contains(i))
            {
                flag=true;
                break;
            }
            my_set.add(i);
        }
        return flag;
    }
}