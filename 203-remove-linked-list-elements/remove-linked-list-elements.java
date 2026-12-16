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
    public ListNode removeElements(ListNode head, int val) {
        while(head!=null&&head.val==val){
            head=head.next;
        }
        ListNode s=head;

        while(s!=null&&s.next!=null){
           if(s.next.val!=val){
            s=s.next;
           }
           else{
            s.next=s.next.next;
           }
        }
        return head;
    }
}