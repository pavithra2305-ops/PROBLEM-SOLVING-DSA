1class Solution {
2   
3    public double checkSpeed(int [] dist,int mid)
4    {
5        double sum =0;
6        for(int i=0;i<dist.length;i++)
7        {
8            sum+=(double)(dist[i]/mid);
9            if(i<dist.length-1)
10            {
11            sum+=(double)(1-(dist[i]/mid));
12            }
13        }
14        System.out.println(sum);
15        return sum;
16    }
17    public int minSpeedOnTime(int[] dist, double hour) {
18        
19        int low=1;
20        int high=10000000;
21        int ans=-1;
22
23        while(low<=high)
24        {
25            int mid=low+(high-low)/2;
26            double speed=checkSpeed(dist,mid);
27            if(speed<=hour)
28            {
29                ans=mid;
30                high=mid-1;
31               
32            }
33            
34            else
35            {
36                low=mid+1;
37            }
38        }
39        return ans;
40    }
41}