// Problem: Implement Stack using Queues
// Platform: leetcode
// Contest: Easy
// Rating/Difficulty: Easy
// Language: Java
// Verdict: Accepted
// URL: https://leetcode.com/problems/implement-stack-using-queues/
// Solved on: 2026-12-30T04:13:10.182Z

class MyStack {
    private Queue<Integer> q;

    public MyStack() {
        q = new LinkedList<>();
    }

    public void push(int x) {
        q.offer(x);
        int size = q.size();
        for (int i = 0; i < size - 1; i++) {
            int store = size - 1;
            int n = q.poll();
            q.offer(n);
        }

    }

    public int pop() {
        return q.poll();
    }

    public int top() {
        return q.peek();
    }

    public boolean empty() {
        return q.isEmpty();
    }
}
