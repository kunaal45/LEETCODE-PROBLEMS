class Solution {
    public int[] rearrangeArray(int[] nums) {
        int n = nums.length;
        int[] arr1 = new int[n/2];   
        int[] arr2 = new int[n/2];
        int c1=0,c2=0;
        for(int i=0;i<n;i++)
        {
            if(nums[i]>=0)
            {
                arr1[c1++]=nums[i];
            }
            else
            {
                arr2[c2++]=nums[i];
            }
        }
        int j=0,k=0;
        for(int i=0;i<n;i++)
        {
            if(i%2==0)
            {
                nums[i]=arr1[j++];
            }
            else
            {
                nums[i]=arr2[k++];
            }
        }
        return nums;
    }
}