1/** 
2 * Forward declaration of guess API.
3 * @param  num   your guess
4 * @return 	     -1 if num is higher than the picked number
5 *			      1 if num is lower than the picked number
6 *               otherwise return 0
7 * int guess(int num);
8 */
9
10public class Solution extends GuessGame {
11    public int guessNumber(int n) {
12        int low=0;
13        int high=n;
14
15        while(low<=high)
16        {
17            int mid=low+(high-low)/2;
18            int guess=guess(mid);
19            if(guess==0)
20            {
21                return mid;
22            }
23            else if(guess==-1)
24            {
25                high=mid-1;
26            }
27            else
28            {
29                low=mid+1;
30            }
31        }
32        return -1;
33        
34    }
35}