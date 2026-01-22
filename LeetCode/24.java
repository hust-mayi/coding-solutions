class Solution {
    public ListNode swapPairs(ListNode head) {
        // 创建哑节点
        ListNode dummy = new ListNode(0);
        dummy.next = head;
        ListNode prev = dummy;

        // 当还有一对节点可以交换时
        while (prev.next != null && prev.next.next != null) {
            // 获取要交换的两个节点
            ListNode first = prev.next;
            ListNode second = first.next;

            // 执行交换
            prev.next = second;          // 连接前一组的最后一个节点到second
            first.next = second.next;    // 将first连接到下一组的第一个节点
            second.next = first;         // 完成交换

            // 移动prev指针到当前交换后的最后一个节点
            prev = first;
        }

        // 返回新头节点
        return dummy.next;
    }
}