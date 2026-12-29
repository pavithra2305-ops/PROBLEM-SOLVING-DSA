1class Solution {
2    public List<List<Integer>> permuteUnique(int[] nums) {
3        
4        List<List<Integer>> res=new ArrayList<>();
5        boolean [] used=new boolean[nums.length];
6        backtrack(res,nums,new ArrayList<>(),used);
7        return res;
8
9    }
10    public void backtrack(List<List<Integer>> res,int [] nums,ArrayList<Integer> temp,boolean []used)
11    {
12        if(temp.size()==nums.length && !(res.contains(temp)))
13        {
14            res.add(new ArrayList<>(temp));
15            return;
16        }
17        if(temp.size()==nums.length)
18        {
19            return;
20        }
21        for(int i=0;i<nums.length;i++)
22        {
23            if(used[i]==true)
24            {
25                continue;
26            }
27              
28            temp.add(nums[i]);
29            used[i]=true;
30           
31        
32        backtrack(res,nums,temp,used);
33        temp.remove(temp.size()-1);
34        used[i]=false;
35        }
36        
37
38    }
39}