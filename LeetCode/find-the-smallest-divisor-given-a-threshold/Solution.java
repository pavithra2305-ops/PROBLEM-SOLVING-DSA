1class Solution {
2    public int max(int [] nums)
3    {
4        int max=Integer.MIN_VALUE;
5        for(int value : nums)
6        {
7            max=Math.max(max,value);
8        }
9        return max;
10    }
11    public int sum(int [] nums,int divisor)
12    {
13        int total=0;
14        for(int value : nums)
15        {
16            total+=(value+divisor-1)/divisor;
17        }
18        return total;
19    }
20    public int smallestDivisor(int[] nums, int threshold) {
21        
22        int low=1;
23        int high=max(nums);
24
25        while(low<=high)
26        {
27            int mid=low+(high-low)/2;
28
29            if(sum(nums,mid)<=threshold)
30            {
31                high=mid-1;
32            }
33            else
34            {
35                low=mid+1;
36            }
37        }
38        return low;
39    }
40}