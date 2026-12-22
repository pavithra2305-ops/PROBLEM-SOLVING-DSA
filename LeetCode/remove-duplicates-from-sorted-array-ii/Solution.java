1class Solution {
2    public int removeDuplicates(int[] nums) {
3        
4        int left=1;
5        int right=nums.length-1;
6        int count=1;
7
8        while(left<=right)
9        {
10            if(nums[left]==nums[left-1])
11            {
12                count++;
13                if(count>2)
14                {
15                   
16                    for(int i=left;i<nums.length-1;i++)
17                    {
18                        nums[i]=nums[i+1];
19                    }
20                    right--;
21                }
22                else
23                {
24                    left++;
25                }
26            }
27            else
28            {
29                count=1;
30                left++;
31                
32            }
33        
34        }
35        return right+1;
36    }
37}