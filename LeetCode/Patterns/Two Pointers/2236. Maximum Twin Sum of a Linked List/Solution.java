class Solution {
    public int pairSum(ListNode head) {
        ListNode slow = head;
        ListNode fast = head;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }
        ListNode prev = null;
        ListNode curr = slow;
        while (curr != null) {
            ListNode nextTemp = curr.next;
            curr.next = prev;
            prev = curr;
            curr = nextTemp;
        }
        int max = 0;
        ListNode f=head;
        ListNode s=prev;
        while (s!= null) {
            max = Math.max(max, f.val + s.val);
            f = f.next;
            s = s.next;
        }
        return max;
    }
}