1class Solution {
2    public int findMin(int[] nums) {
3        int low=0;
4        int high=nums.length-1;
5        int mini=Integer.MAX_VALUE;
6        int mid=0;
7
8        while(low<=high)
9        {
10              mid=low+(high-low)/2;
11            if(nums[mid]<mini)
12            {
13                mini=nums[mid];
14            }
15            if(nums[low]<nums[high])
16            {
17                high=mid;
18            }
19            else
20            {
21                low=mid+1;
22            }
23        }
24        return mini;
25    }
26}