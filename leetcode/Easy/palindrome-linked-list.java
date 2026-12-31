// Problem: Palindrome Linked List
// Platform: leetcode
// Rating/Difficulty: Easy
// Language: java
// Verdict: Accepted
// URL: https://leetcode.com/problems/palindrome-linked-list/
// Solved on: 2026-12-31T17:35:17.719Z

/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */
class Solution {
    public boolean isPalindrome(ListNode head) {
        int size = 0;
        ListNode temp = head;
        while (temp != null) {
            size++;
            temp = temp.next;
        }
        int arr[] = new int[size];
        temp=head;
        int i = 0;
        while (temp != null) {
            arr[i] = temp.val;
            i++;
            temp = temp.next;
        }
        int left = 0;
        int right = arr.length-1;
        while (left < right) {
            if (arr[left] != arr[right]) {
                return false;

            }
            right--;
            left++;

        }
        return true;
    }
}