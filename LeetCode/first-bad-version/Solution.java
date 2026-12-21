1/* The isBadVersion API is defined in the parent class VersionControl.
2      boolean isBadVersion(int version); */
3
4public class Solution extends VersionControl {
5    public int firstBadVersion(int n) {
6       int low=1;
7       int high=n;
8       while(low<high)
9       {
10        int mid=low+(high-low)/2;
11        if(isBadVersion(mid))
12        {
13            high=mid;
14        }
15        else
16        {
17            low=mid+1;
18        }
19       }
20       return low;
21        
22    }
23}