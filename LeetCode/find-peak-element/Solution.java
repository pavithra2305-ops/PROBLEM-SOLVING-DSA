1class Solution {
2    public int findPeakElement(int[] nums) {
3        for(int i=1;i<nums.length-1;i++)
4        {
5            if(nums[i]>nums[i-1]&&nums[i]>nums[i+1])
6            {
7                return i;
8            }
9            
10        }
11        return -1;
12    }
13}