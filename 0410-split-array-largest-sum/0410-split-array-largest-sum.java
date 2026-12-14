class Solution {
    public int splitArray(int[] nums, int k) {
       int totalSum = 0 ;
       int maxElement = 0;

       for(int i=0;i<nums.length;i++)
       {
            totalSum += nums[i];
            maxElement = Math.max(nums[i],maxElement);
       } 

       int l = maxElement;
       int h = totalSum;

       while(l<h)
       {
        int mid = l+(h-l)/2;

        int sum = 0;
       
        int count = 1;

        for(int i=0;i<nums.length;i++)
        {
            if(sum + nums[i] > mid)
            {
                count++;
                sum = nums[i];
            }
            else
            {
                sum += nums[i];
            }
        }

        if(count > k)
        {
            l = mid+1;
        }
        else
        {
            h = mid;
        }
       }
       return l;
    }
}