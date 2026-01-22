public class Solution {
    public ListNode getIntersectionNode(ListNode headA, ListNode headB) {
        if (headA == null || headB == null) {
            return null;
        }

        ListNode pA = headA;
        ListNode pB = headB;

        while (pA != pB) {
            // 如果pA走到链表A末尾，转到链表B头部
            pA = (pA == null) ? headB : pA.next;

            // 如果pB走到链表B末尾，转到链表A头部
            pB = (pB == null) ? headA : pB.next;
        }

        // 返回相交节点，如果不相交则返回null
        return pA;
    }
}