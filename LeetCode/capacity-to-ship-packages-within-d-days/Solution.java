1class Solution {
2    public int check(int mid,int []weights)
3    {
4        int load=0;
5        int day=1;
6
7       for(int wt : weights)
8       {
9        if(load+wt<=mid)
10        {
11            load+=wt;
12        }
13        else
14        {
15            day++;
16            load=wt;
17        }
18       }
19       return day;
20    }
21    public int shipWithinDays(int[] weights, int days) {
22        int low=0;
23        int high=0;
24
25        for(int i=0;i<weights.length;i++)
26        {
27            low=Math.max(low,weights[i]);
28            high+=weights[i];
29        }
30        while(low<=high)
31        {
32            int mid=low+(high-low)/2;
33            if(check(mid,weights)<=days)
34            {
35                high=mid-1;
36            }
37            else
38            {
39                low=mid+1;
40            }
41        
42        }
43        return low;
44    }
45}