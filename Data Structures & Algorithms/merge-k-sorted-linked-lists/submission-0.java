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
    public ListNode mergeKLists(ListNode[] lists) {
        // lists[0] is ref of head of first list
        //using divide and conquer

        //handle empty input
        if(lists==null || lists.length==0) return null;

        //distance between two lists being merged
        int interval =1;
        while(interval<lists.length){
            for(int i =0; i+interval<lists.length; i+=2*interval){
                lists[i] = mergePairs(lists[i], lists[i+interval]);
            }
            interval*=2;
        }

        return lists[0];

    }


    //helper method
    private ListNode mergePairs(ListNode l1, ListNode l2){
        ListNode dummy = new ListNode(0);
        ListNode curr = dummy;

        while(l1!=null && l2!=null){
            if(l1.val<=l2.val){
                curr.next=l1;
                l1=l1.next;
            } else{
                curr.next=l2;
                l2=l2.next;
            }

            curr = curr.next;
        }

        //merge remaining
        curr.next = (l1!=null) ? l1: l2;
        return dummy.next;
    }
}