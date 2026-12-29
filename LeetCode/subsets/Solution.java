1class Solution {
2    public List<List<Integer>> subsets(int[] nums) {
3        List<List<Integer>> res=new ArrayList<>();
4        backtrack(nums,0,res,new ArrayList<>());
5        return res;
6    }
7    public void backtrack(int [] nums,int index,List<List<Integer>> res,ArrayList<Integer> temp)
8    {
9        if(index==nums.length)
10        {
11            res.add(new ArrayList<>(temp));
12            return;
13        }
14        temp.add(nums[index]);
15        backtrack(nums,index+1,res,temp);
16        temp.remove(temp.size()-1);
17        backtrack(nums,index+1,res,temp);
18    }
19}