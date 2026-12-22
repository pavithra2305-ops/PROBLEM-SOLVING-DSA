1class Solution {
2    public int bagOfTokensScore(int[] tokens, int power) {
3        int score=0;
4        int left=0;
5        int right=tokens.length-1;
6        int max=0;
7        Arrays.sort(tokens);
8         
9
10        while(left<=right)
11        {
12            if(tokens[left]<=power)
13            {
14                power-=tokens[left];
15                score++;
16                left++;
17                max=Math.max(max,score);
18            }
19            else if(score>=1)
20            {
21                power+=tokens[right];
22                score--;
23                right--;
24            }
25            else
26            {
27                break;
28            }
29           
30        }
31        return max;
32    }
33}