class Solution {
    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        // 步骤1：初始化
        ListNode dummy = new ListNode(0);  // 哑节点
        ListNode curr = dummy;             // 当前指针
        int carry = 0;                     // 进位

        // 步骤2：遍历两个链表
        while (l1 != null || l2 != null || carry != 0) {
            // 获取当前位的值
            int val1 = (l1 != null) ? l1.val : 0;
            int val2 = (l2 != null) ? l2.val : 0;

            // 计算和
            int sum = val1 + val2 + carry;

            // 计算当前位和进位
            int digit = sum % 10;
            carry = sum / 10;

            // 创建新节点
            curr.next = new ListNode(digit);
            curr = curr.next;

            // 移动指针
            if (l1 != null) l1 = l1.next;
            if (l2 != null) l2 = l2.next;
        }

        // 步骤3：返回结果
        return dummy.next;
    }
}