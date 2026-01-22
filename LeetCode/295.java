class MedianFinder {
    private PriorityQueue<Integer> maxHeap; // 左边部分，大顶堆
    private PriorityQueue<Integer> minHeap; // 右边部分，小顶堆

    public MedianFinder() {
        // 大顶堆：存储较小的一半数字
        maxHeap = new PriorityQueue<>((a, b) -> b - a);
        // 小顶堆：存储较大的一半数字
        minHeap = new PriorityQueue<>();
    }

    public void addNum(int num) {
        // 先加入大顶堆
        maxHeap.offer(num);

        // 确保大顶堆的最大值 <= 小顶堆的最小值
        minHeap.offer(maxHeap.poll());

        // 平衡两个堆的大小
        // 保证大顶堆的大小 >= 小顶堆的大小（最多多1个）
        if (maxHeap.size() < minHeap.size()) {
            maxHeap.offer(minHeap.poll());
        }
    }

    public double findMedian() {
        if (maxHeap.size() > minHeap.size()) {
            // 奇数个元素
            return maxHeap.peek();
        } else {
            // 偶数个元素
            return (maxHeap.peek() + minHeap.peek()) / 2.0;
        }
    }
}