

class Solution {
    public int[][] kClosest(int[][] points, int k) {
        int[][] op = new int[k][2];

        PriorityQueue<int[]> pq = new PriorityQueue<>(new Comparator<int[]>() {
            @Override
            public int compare(int a[], int b[]) {
                long a_val = (long) a[0] * a[0] + (long) a[1] * a[1];
                long b_val = (long) b[0] * b[0] + (long) b[1] * b[1];
                return Long.compare(a_val, b_val);
            }
        });

        for (int i = 0; i < points.length; i++) {
            pq.add(points[i]);
        }

        for (int i = 0; i < k; i++) {
            op[i] = pq.poll();
        }

        return op;
    }
}