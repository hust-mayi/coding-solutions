class Solution {
    public Node copyRandomList(Node head) {
        if (head == null) return null;

        // 步骤1：创建哈希表
        Map<Node, Node> map = new HashMap<>();

        // 步骤2：第一次遍历，创建所有新节点
        Node curr = head;
        while (curr != null) {
            map.put(curr, new Node(curr.val));
            curr = curr.next;
        }

        // 步骤3：第二次遍历，设置next和random指针
        curr = head;
        while (curr != null) {
            Node newNode = map.get(curr);
            newNode.next = map.get(curr.next);
            newNode.random = map.get(curr.random);
            curr = curr.next;
        }

        // 步骤4：返回新链表头节点
        return map.get(head);
    }
}