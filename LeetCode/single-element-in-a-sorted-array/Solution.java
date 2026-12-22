1class Solution {
2    public int singleNonDuplicate(int[] nums) {
3        int low=0;
4        int high=nums.length-1;
5        while(low<high)
6        {
7            int mid=low+(high-low)/2;
8            if(mid%2==1)
9            {
10                mid--;
11            }
12            if(nums[mid]==nums[mid+1])
13            {
14                low=mid+2;
15            }
16            else
17            {
18                high=mid;
19            }
20        }
21        return nums[low];
22    }
23}