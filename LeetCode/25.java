class Solution {
    public ListNode reverseKGroup(ListNode head, int k) {
        if (head == null || k == 1) return head;

        ListNode dummy = new ListNode(0);
        dummy.next = head;
        ListNode prev = dummy; // 上一组的尾节点

        while (head != null) {
            // 检查是否有k个节点
            ListNode tail = prev;
            for (int i = 0; i < k; i++) {
                tail = tail.next;
                if (tail == null) {
                    return dummy.next; // 不足k个，直接返回
                }
            }

            // 记录下一组的头节点
            ListNode nextGroupHead = tail.next;

            // 翻转当前组
            ListNode[] reversed = reverse(head, tail);
            ListNode newHead = reversed[0];
            ListNode newTail = reversed[1];

            // 连接翻转后的组
            prev.next = newHead;
            newTail.next = nextGroupHead;

            // 更新指针
            prev = newTail;
            head = nextGroupHead;
        }

        return dummy.next;
    }

    // 翻转从head到tail的链表，返回翻转后的头和尾
    private ListNode[] reverse(ListNode head, ListNode tail) {
        ListNode prev = tail.next; // 注意：这里prev初始为tail.next，这样翻转后能正确连接
        ListNode curr = head;

        while (prev != tail) {
            ListNode next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }

        return new ListNode[]{tail, head};
    }
}