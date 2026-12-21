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
13                   return letters[mid+1];
14                
15                
16            }
17            else if(letters[mid]<target)
18            {
19                low=mid+1;
20            }
21            else
22            {
23                index=mid;
24               
25                high=mid-1;
26            }
27        }
28        return letters[index];
29       
30    }
31}