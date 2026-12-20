1class Solution {
2    public int subarraySum(int[] nums, int k) {
3        HashMap<Integer,Integer> map=new HashMap<>();
4        map.put(0,1);
5        int prefixsum=0;
6        int count=0;
7        for(int i=0;i<nums.length;i++)
8        {
9            prefixsum+=nums[i];
10            int rem=prefixsum-k;
11            if(map.containsKey(rem))
12            {
13                count=count+map.get(rem);
14            }
15            map.put(prefixsum,map.getOrDefault(prefixsum,0)+1);
16        }
17        return count;
18    }
19}