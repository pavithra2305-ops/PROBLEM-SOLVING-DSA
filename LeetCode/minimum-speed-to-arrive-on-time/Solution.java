1class Solution {
2   
3    public double checkSpeed(int [] dist,int mid)
4    {
5        double sum =0;
6        for(int i=0;i<dist.length;i++)
7        {
8            
9            if(i<dist.length-1)
10            {
11            sum+=Math.ceil((double)dist[i]/mid);
12            }
13            else
14            {
15                 sum+=(double)dist[i]/mid;
16            }
17        }
18        System.out.println(sum);
19        return sum;
20    }
21    public int minSpeedOnTime(int[] dist, double hour) {
22        
23        int low=1;
24        int high=10000000;
25        int ans=-1;
26
27        while(low<=high)
28        {
29            int mid=low+(high-low)/2;
30            double speed=checkSpeed(dist,mid);
31            if(speed<=hour)
32            {
33                ans=mid;
34                high=mid-1;
35               
36            }
37            
38            else
39            {
40                low=mid+1;
41            }
42        }
43        return ans;
44    }
45}