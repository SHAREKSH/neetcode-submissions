class Solution {
    public int lastStoneWeight(int[] stones) {

        PriorityQueue<Integer> pq =
            new PriorityQueue<>((a, b) -> Integer.compare(b, a));

        for (int num : stones) {
            pq.add(num);
        }

        while (pq.size() > 1) {

            int a = pq.poll();
            int b = pq.poll();

            int rem = Math.abs(a - b);

            pq.add(rem);
        }

        if (pq.isEmpty())
            return 0;
        else
            return pq.poll();
    }
}
