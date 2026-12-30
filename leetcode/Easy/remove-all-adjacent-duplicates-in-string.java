// Problem: Remove All Adjacent Duplicates In String
// Platform: leetcode
// Rating/Difficulty: Easy
// Language: java
// Verdict: Accepted
// URL: https://leetcode.com/problems/remove-all-adjacent-duplicates-in-string/
// Solved on: 2026-12-30T16:23:27.205Z

class Solution {
    private Stack<Character> q;

    public String removeDuplicates(String s) {
        StringBuilder str = new StringBuilder();
        q = new Stack<>();
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if (!q.isEmpty() && s.charAt(i) == q.peek()) {
                q.pop();
            } else {
                q.push(ch);
            }

        }

for(int i=0; i<q.size(); i++){
    str.append(q.get(i));
}
        return str.toString();
    }
}