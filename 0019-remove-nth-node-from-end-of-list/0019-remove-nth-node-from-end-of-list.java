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
    public ListNode removeNthFromEndBrute(ListNode head, int n) {
        int cnt = 0;
        ListNode temp = head;

        while(temp!=null){
            cnt++;
            temp = temp.next;
        }

        if(cnt == n){
            ListNode newHead = head.next;
            return newHead;
        }

        int res = cnt - n;
        temp = head;
        while(temp != null){
            res--;
            if(res == 0){
                break;
            }
            temp = temp.next;
        }

        temp.next = temp.next.next;

        return head;
    }

    public ListNode removeNthFromEnd(ListNode head, int n) {
        if (head.next == null) return null;

        ListNode fast = head;
        ListNode slow = head;

        for(int i=0; i<n; i++){
            fast = fast.next;
        }

        if(fast == null) return head.next;

        while(fast.next != null){
            fast = fast.next;
            slow = slow.next;
        }

        if (slow.next != null) {
            slow.next = slow.next.next;
        }
        
        return head;
    }
}