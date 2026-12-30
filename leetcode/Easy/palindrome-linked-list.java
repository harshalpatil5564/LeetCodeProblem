// Problem: Palindrome Linked List
// Platform: leetcode
// Contest: Easy
// Rating/Difficulty: Easy
// Language: Java
// Verdict: Accepted
// URL: https://leetcode.com/problems/palindrome-linked-list/submissions/2227829974/
// Solved on: 2026-12-30T04:11:55.496Z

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