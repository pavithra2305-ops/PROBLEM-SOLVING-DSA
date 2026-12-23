1int findPeakElement(int* nums, int numsSize) {
2    int size = numsSize;
3    for(int i =0;i<size;i++)
4    {
5        int left = (i==0) || (nums[i]>nums[i-1]);
6        int right = (i==size-1) || (nums[i]>nums[i+1]);
7        if(left && right)
8        {
9            return i;
10        }
11    }
12    return -1;
13}