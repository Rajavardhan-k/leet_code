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
    public int pairSum(ListNode head) {
        ListNode prev=null;
        ListNode curr=head;
        while (curr!=null) {
            ListNode n=curr.next;
            curr.next=prev;
            prev=curr;
            curr=n;
        }
        int max=0;
        while(head!=null){
            max=Math.max(max,head.val+prev.val);
            head=head.next;
            prev=prev.next;
        }
        return max;
    }
}