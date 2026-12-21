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
13            if(nums[low]==nums[mid] && nums[high]==nums[mid])
14            {
15                low++;
16                high--;
17
18            }
19            else if(nums[mid]<nums[high])
20            {
21                if(target>nums[mid] && target<=nums[high])
22                {
23                    low=mid+1;
24                }
25                else
26                {
27                    high=mid-1;
28                }
29            }
30            else  
31            {
32                if(nums[low]<=target || nums[mid]>target)
33                {
34                    high=mid-1;
35                }
36                else
37                {
38                    low=mid+1;
39                }
40            }
41        }
42        return false;
43    }
44}