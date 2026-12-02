class StockSpanner {
    Stack<Integer> stack;
    ArrayList<Integer> arr;
    int pointer = 0;
    public StockSpanner() {
        stack = new Stack<>();
        arr = new ArrayList<>();
    }

    public int next(int price) {
        int op = 0;
        while (!stack.isEmpty()) {
            if (arr.get(stack.peek()) > price) {
                op = pointer - stack.peek();
                stack.push(pointer);
                break;
            } else {
                stack.pop();
            }
        }

        if (stack.isEmpty()) {
            stack.push(pointer);
            op = pointer+1;
        }
        arr.add(price);
        pointer++;
        return op;
    }
}

/**
 * Your StockSpanner object will be instantiated and called as such:
 * StockSpanner obj = new StockSpanner();
 * int param_1 = obj.next(price);
 */