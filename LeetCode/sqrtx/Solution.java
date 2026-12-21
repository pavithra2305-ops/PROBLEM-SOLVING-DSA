1class Solution {
2    public int mySqrt(int x) {
3        int low=0;
4        int high=x-1;
5        int index=0;
6
7        while(low<=high)
8        {
9            int mid=low+(high-low)/2;
10             if(mid*mid>x)
11             {
12                high=mid-1;
13             }else
14             {
15                index=mid;
16                low=mid+1;
17             }
18
19        }
20        return index;
21    }
22}