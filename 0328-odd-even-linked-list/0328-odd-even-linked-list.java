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
// class Solution {
//     public ListNode oddEvenList(ListNode head) {

//         if(head == null || head.next == null) return head;

//         ListNode temp1 = head;
//         ListNode temp2 = head.next;

//         ListNode oddDummy = new ListNode(-1);
//         ListNode evenDummy = new ListNode(-1);

//         ListNode oddTemp = oddDummy;
//         ListNode evenTemp = evenDummy;

//         while(temp1 != null && temp1.next != null){
//             oddTemp.next = temp1;
//             temp1 = temp1.next.next;
//             oddTemp = oddTemp.next;
//         }

//         while(temp2 != null && temp2.next != null){
//             evenTemp.next = temp2;
//             temp2 = temp2.next.next;
//             evenTemp = evenTemp.next;
//         }

//         temp1.next = evenDummy.next;
//         evenDummy.next = null;
//         head = oddDummy.next;
//         oddDummy.next = null;

//         return head;
//     }
// }

class Solution {
    public ListNode oddEvenList(ListNode head) {
        if (head == null || head.next == null) return head;

        ListNode odd = head;
        ListNode even = head.next;
        ListNode evenHead = head.next;

        while (even != null && even.next != null) {
            odd.next = odd.next.next;
            even.next = even.next.next;

            odd = odd.next;
            even = even.next;   
        }

        odd.next = evenHead;
        return head;
    }
}