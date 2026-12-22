1class Solution {
2    public int maxi(int [] piles)
3    {
4        int maxi=piles[0];
5        for(int a : piles)
6        {
7            maxi=Math.max(a,maxi);
8        }
9        return maxi;
10    }
11    public int check(int[] piles,int mid)
12    {
13        int total=0;
14        for(int a : piles)
15        {
16            total+=(a+mid-1)/mid;
17        }
18        return (long)total;
19    }
20    public int minEatingSpeed(int[] piles, int h) {
21        int low=1;
22        int high=maxi(piles);
23
24        while(low<=high)
25        {
26            int mid=low+(high-low)/2;
27            if(check(piles,mid)<=h)
28            {
29                high=mid-1;
30            }
31            else
32            {
33                low=mid+1;
34            }
35        }
36        return low;
37    }
38}