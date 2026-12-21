1class Solution {
2    public int[] searchRange(int[] nums, int target) {
3        
4        int left=bs1(nums,target);
5        int right=bs2(nums,target);
6        return new int[]{left,right};
7        
8        
9    }
10    public int bs1(int[]nums,int target){
11        int low=0;
12        int high=nums.length-1;
13        int index=-1;
14        while(low<=high)
15        {
16            int mid=low+(high-low)/2;
17            if(nums[mid]==target)
18            {
19                index=mid;
20                high=mid-1;
21            }
22            else if(target>nums[mid])
23            {
24                low=mid+1;
25            }
26            else{
27                high=mid-1;
28            }
29            
30        }
31        return index;
32    }
33         public int bs2(int[]nums,int target){
34        int low=0;
35        int high=nums.length-1;
36        int index=-1;
37        while(low<=high)
38        {
39            int mid=low+(high-low)/2;
40            if(nums[mid]==target)
41            {
42                index=mid;
43                low=mid+1;
44            }
45            else if(target>nums[mid])
46            {
47                low=mid+1;
48            }
49            else{
50                high=mid-1;
51            }
52            
53        }
54        return index;
55    }
56}