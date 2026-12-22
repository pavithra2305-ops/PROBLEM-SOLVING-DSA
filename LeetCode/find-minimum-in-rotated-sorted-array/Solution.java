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
15            if(low<=mid-1 && mid+1<=high)
16            {
17               if(nums[mid-1]<nums[mid+1])
18               {
19                high=mid-1;
20               }
21               else
22               {
23                low=mid+1;
24               }
25            }
26            else
27            {
28                if(low<=mid-1)
29                {
30                    high=mid-1;
31                }
32                else
33                {
34                    low=mid+1;
35                }
36            }
37        }
38        return mini;
39    }
40}