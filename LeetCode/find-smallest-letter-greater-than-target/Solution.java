1class Solution {
2    public char nextGreatestLetter(char[] letters, char target) {
3        int low=0;
4        int high=letters.length-1;
5         
6        int index=0;
7
8        while(low<=high)
9        { int mid=low+(high-low)/2;
10         
11            if(letters[mid]==target)
12            {
13                   if(mid+1<letters.length)
14                   {
15                    return letters[mid+1];
16                   }
17                
18                
19            }
20            else if(letters[mid]<target)
21            {
22                low=mid+1;
23            }
24            else
25            {
26                index=mid;
27               
28                high=mid-1;
29            }
30        }
31        return letters[index];
32       
33    }
34}