1class Solution {
2    public int bagOfTokensScore(int[] tokens, int power) {
3        int score=0;
4        int left=0;
5        int right=tokens.length-1;
6
7        while(left<=right)
8        {
9            if(tokens[left]<=power)
10            {
11                power-=tokens[left];
12                score++;
13                left++;
14            }
15            else if(score>=1)
16            {
17                power+=tokens[right];
18                score--;
19                right--;
20            }
21            else
22            {
23                left++;
24            }
25           
26        }
27        return score;
28    }
29}