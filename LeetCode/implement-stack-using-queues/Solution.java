1
2class MyStack {
3
4    Queue<Integer> q = new LinkedList<>();
5
6    public MyStack() {
7        
8    }
9    
10    public void push(int x) {
11        q.add(x);
12        int n = q.size();
13
14        for(int i=0; i<n-1; i++) {
15            q.add(q.remove());
16        }
17    }
18    
19    public int pop() {
20        return q.remove();
21    }
22    
23    public int top() {
24        return q.peek();
25    }
26    
27    public boolean empty() {
28        return q.isEmpty();
29    }
30}
31