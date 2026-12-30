// Problem: Baseball Game
// Platform: leetcode
// Rating/Difficulty: Easy
// Language: java
// Verdict: Accepted
// URL: https://leetcode.com/problems/baseball-game/
// Solved on: 2026-12-30T17:26:53.305Z

class Solution {
    private Stack<Integer> q;

    public int calPoints(String[] operations) {
        q = new Stack<Integer>();
        for (int i = 0; i < operations.length; i++) {
            String ch = operations[i];
            if (ch.equals("C")) {
                q.pop();
            } else if (ch.equals("D")) {
                int x = 2 * q.peek();
                q.push(x);
            }

            else if (ch.equals("+")) {
                 int top = q.pop();
            int newsum = top + q.peek();
            q.push(top);
            q.push(newsum);
            } else {
                q.push(Integer.parseInt(ch));
                
            }
          

        }
        int sum = 0;
        for (int x : q) {
            sum += x;
        }
        return sum;
    }
}