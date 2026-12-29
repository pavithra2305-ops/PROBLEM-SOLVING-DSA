1class Solution {
2    public List<List<Integer>> combinationSum(int[] candidates, int target) {
3        List<List<Integer>> res=new ArrayList<>();
4        backtrack(res,0,new ArrayList<>(),candidates,target);
5        return res;
6    }
7    public void backtrack(List<List<Integer>> res,int index ,ArrayList<Integer> temp,int [] candidates,int target)
8    {
9        if(target==0)
10        {
11            res.add(new ArrayList<>(temp));
12            return;
13        }
14        if(target<0 || candidates.length==index)
15        {
16            return;
17        }
18        temp.add(candidates[index]);
19        backtrack(res,index,temp,candidates,target-candidates[index]);
20        temp.remove(temp.size()-1);
21        backtrack(res,index+1,temp,candidates,target);
22    }
23}