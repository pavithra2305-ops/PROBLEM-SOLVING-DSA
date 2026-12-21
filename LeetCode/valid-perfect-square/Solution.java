1class Solution {
2    public boolean isPerfectSquare(int num) {
3       int low=0;
4       int high=num;
5       while(low<=high)
6       {
7        int mid=low+(high-low)/2;
8        if((long)mid*mid==num)
9        {
10            return true;
11        }
12        else if((long)mid*mid<num)
13        {
14            low=mid+1;
15        }
16        else
17        {
18            high=mid-1;
19        }
20       } 
21       return false;
22    }
23}