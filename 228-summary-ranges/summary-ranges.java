class Solution {
    public List<String> summaryRanges(int[] nums) {
        List<String> lst = new ArrayList<>();
        int n = nums.length,i=0;
        while(i<n)
        {
            int num = nums[i];
            while(i<n-1 && nums[i+1]==nums[i]+1)
            {
                i++;
            }
            if(num==nums[i])
            {
                lst.add(String.valueOf(num));
            }
            else
            {
                lst.add(num+"->"+nums[i]);
            }
            i++;
        }
        return lst;
    }
}