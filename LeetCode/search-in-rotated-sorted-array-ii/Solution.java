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
21                if(nums[high]==target)
22                {
23                    return true;
24                }
25                if(target>nums[mid] && target<nums[high])
26                {
27                    low=mid+1;
28                }
29                else
30                {
31                    high=mid-1;
32                }
33            }
34            else  
35            {
36                if(nums[low]==target)
37                {
38                    return true;
39                }
40                 if(nums[mid]>target)
41                 
42                 {
43                    high=mid-1;
44                 }
45                 if(nums[low]<target)
46                {
47                    low++;
48                }
49                else
50                {
51                    low=mid+1;
52                }
53            }
54        }
55        return false;
56    }
57}