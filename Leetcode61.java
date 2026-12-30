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
    public ListNode rotateRight(ListNode head, int k) {
        if(head==null  || head.next==null){
            return head;
        }
        if(k==0){
            return head;
        }
        int s=1;
        ListNode temp=head;
        while(temp.next!=null){
            s++;
            temp=temp.next;
        }
        k=k%s;
        int l=s-k;
        int i=0;
        ListNode nn=head;
        while(i<l-1){
            nn=nn.next;
            i++;
        }
        temp.next=head;
        head=nn.next;
        nn.next=null;
        return head;
    }
}
