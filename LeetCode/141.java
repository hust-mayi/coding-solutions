public class Solution {
    public boolean hasCycle(ListNode head) {
        // 边界条件：空链表或只有一个节点且无环
        if (head == null || head.next == null) {
            return false;
        }

        ListNode slow = head;
        ListNode fast = head;

        while (fast != null && fast.next != null) {
            slow = slow.next;        // 慢指针走一步
            fast = fast.next.next;   // 快指针走两步

            if (slow == fast) {      // 相遇，有环
                return true;
            }
        }

        return false;  // 快指针到达末尾，无环
    }
}