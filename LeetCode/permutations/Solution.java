1class Solution {
2    public List<List<Integer>> permute(int[] nums) {
3
4        List<List<Integer>> res=new ArrayList<>();
5        backtrack(nums,res,new ArrayList<>());
6        return res;
7        
8    }
9    public void backtrack(int [] nums,List<List<Integer>> res ,ArrayList<Integer> temp)
10    {
11        if(temp.size()==nums.length)
12        {
13            res.add(new ArrayList<>(temp));
14            return;
15        }
16        for(int num: nums)
17        {
18            if(temp.contains(num))
19            {
20                continue;
21            }
22            temp.add(num);
23            backtrack(nums,res,temp);
24            temp.remove(temp.size()-1);
25        }
26    }
27}