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
    public ListNode reverseKGroup(ListNode head, int k) {
        
        ListNode result = null;
        ListNode connect = null;
        boolean flag = false;
        
        ListNode start = head;
        ListNode end = head;
        int count = 1;

        while(end != null)
        {
            while(count < k)
            {
                if(end.next == null) {
                    flag = true;
                    break;
                }
                
                end = end.next;
                count++;
            }

            if(flag) break;

            ListNode nextWin = end.next;

            ListNode curr = start;
            ListNode prev = null;
            ListNode prePrev = null;
            while(curr != nextWin){
                prev = curr;
                curr = curr.next;
                prev.next = prePrev;
                prePrev = prev;
            }

            if(connect == null) {
                result = prePrev;
            }
            else{
                connect.next = prePrev;
            }
            connect = start;
            start = nextWin;
            end = nextWin;
            count = 1;
        }

        connect.next = start;
        return result;
    }
}