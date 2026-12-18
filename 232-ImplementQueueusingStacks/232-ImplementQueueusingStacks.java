// Last updated: 18/12/2026, 11:22:24
1import java.util.ArrayDeque;
2import java.util.Deque;
3
4class MyQueue {
5    private Deque<Integer> inStack;
6    private Deque<Integer> outStack;
7
8    public MyQueue() {
9        inStack = new ArrayDeque<>();
10        outStack = new ArrayDeque<>();
11    }
12
13    public void push(int x) {
14        inStack.push(x);
15    }
16
17    public int pop() {
18        shiftStacks();
19        return outStack.pop();
20    }
21
22    public int peek() {
23        shiftStacks();
24        return outStack.peek();
25    }
26
27    public boolean empty() {
28        return inStack.isEmpty() && outStack.isEmpty();
29    }
30
31    private void shiftStacks() {
32        if (outStack.isEmpty()) {
33            while (!inStack.isEmpty()) {
34                outStack.push(inStack.pop());
35            }
36        }
37    }
38}