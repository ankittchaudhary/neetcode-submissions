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
    public void reorderList(ListNode head) {
        if(head==null || head.next==null) return;

        ListNode slow = head;
        ListNode fast = head.next; //so we get slow at where we need partition

        while(fast!=null && fast.next!=null){
            slow=slow.next;
            fast=fast.next.next;
        }
        // now slow will be there where we need partition
        ListNode secondHalf = slow.next;
        slow.next=null; //we separated the first half

        //now reverse second half //3 pointer approach
        ListNode prev = null;
        ListNode curr = secondHalf;

        while(curr!=null){
            ListNode next = curr.next;
            curr.next=prev;
            prev=curr;
            curr=next;
        }
        //now prev will be head of reversed second half

        //now merge both halves
        ListNode first = head;
        ListNode second = prev;

        while(second!=null){
            ListNode temp1=first.next;
            ListNode temp2 = second.next;

            first.next=second;
            second.next=temp1;

            first=temp1;
            second=temp2;
        }
    }
}
