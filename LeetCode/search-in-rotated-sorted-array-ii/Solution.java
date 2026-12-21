1class Solution {
2    public boolean search(int[] nums, int target) {
3        int low=0;
4        int high=nums.length-1;
5
6        while(low<=high)
7        {
8            int mid=low+(high-low)/2;
9            if(nums[mid]==target)
10            {
11                return true;
12            }
13            else if(nums[mid]<target)
14            {
15                if(target>nums[mid] && target<=nums[high])
16                {
17                    low=mid+1;
18                }
19                else
20                {
21                    high=mid-1;
22                }
23            }
24            else
25            {
26                if(nums[low]>=target || nums[mid]>target)
27                {
28                    high=mid-1;
29                }
30                else
31                {
32                    low=mid+1;
33                }
34            }
35        }
36        return false;
37    }
38}