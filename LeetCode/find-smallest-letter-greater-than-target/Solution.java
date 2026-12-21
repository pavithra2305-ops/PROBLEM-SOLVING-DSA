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
13               return letters[mid];
14                
15            }
16            else if(letters[mid]<target)
17            {
18                low=mid+1;
19            }
20            else
21            {
22                index=mid;
23               
24                high=mid-1;
25            }
26        }
27        return letters[index];
28       
29    }
30}