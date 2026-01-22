class Solution {
    public ListNode reverseList(ListNode head) {
        ListNode prev = null;     // 前一个节点
        ListNode curr = head;     // 当前节点

        while (curr != null) {
            // 保存下一个节点
            ListNode next = curr.next;

            // 反转当前节点的指针
            curr.next = prev;

            // 移动指针
            prev = curr;
            curr = next;
        }

        // 返回新的头节点
        return prev;
    }
}