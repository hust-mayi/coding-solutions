class Solution {
    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        // 创建哑节点，简化边界处理
        ListNode dummy = new ListNode(-1);
        ListNode current = dummy;

        // 比较两个链表的节点，将较小的连接到新链表
        while (list1 != null && list2 != null) {
            if (list1.val <= list2.val) {
                current.next = list1;
                list1 = list1.next;
            } else {
                current.next = list2;
                list2 = list2.next;
            }
            current = current.next;
        }

        // 处理剩余节点
        current.next = (list1 != null) ? list1 : list2;

        return dummy.next;
    }
}