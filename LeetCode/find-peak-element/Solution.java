1class Solution {
2    public int findPeakElement(int[] nums) {
3       int n=nums.length;
4        
5        if(n==1 || (nums[0]>nums[n-1]))
6        {
7        return 0;
8    }
9    if(nums[n-1]>nums[n-2])
10    {
11        return n-1;
12    }
13    int low=1;
14    int high=n-2;
15
16    while(low<=high)
17    {
18        int mid=low+(high-low)/2;
19        if(nums[mid]>nums[mid-1] && nums[mid]>nums[mid+1])
20        {
21            return mid;
22        }
23        else if(nums[mid]>nums[mid-1])
24        {
25            low=mid+1;
26        }
27        else
28        {
29            high=mid+1;
30        }
31    }
32    return -1;
33
34    }
35}