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
    public ListNode deleteDuplicates(ListNode head) {
        if(head==null || head.next==null){
            return head;
        }
        int i=head.val;
        ListNode temp=head;
        ListNode p=head;
        while(temp!=null){
            if(i==temp.val){
                temp=temp.next;
                continue;
            }

            p.next=temp;
            p=temp;
            i=p.val;
            temp=temp.next;
        }
        p.next = null;
        
        return head;
    }
}