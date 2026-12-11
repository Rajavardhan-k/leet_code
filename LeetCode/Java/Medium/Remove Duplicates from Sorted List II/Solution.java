class Solution {
    public ListNode deleteDuplicates(ListNode head) {
        ListNode dummy=new ListNode(0,head);
        ListNode temp=dummy;
        while (temp.next!=null&&temp.next.next!=null) {
            if (temp.next.val == temp.next.next.val) {
                int dup=temp.next.val;
                while (temp.next!=null&&temp.next.val==dup) {
                    temp.next=temp.next.next;
                }
            } else {
                temp=temp.next;
            }
        }
        return dummy.next;
    }
}
