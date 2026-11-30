class StockSpanner {
    private final List<int[]> monoDecreased;

    public StockSpanner() {
        monoDecreased = new ArrayList<>();
    }
    
    public int next(int price) {
        int day = 1;
        while (monoDecreased.size() > 0 && monoDecreased.get(monoDecreased.size() - 1)[0] <= price) {
            day += monoDecreased.remove(monoDecreased.size() - 1)[1];
        }
        monoDecreased.add(new int[]{price, day});
        return day;
    }
}

/**
 * Your StockSpanner object will be instantiated and called as such:
 * StockSpanner obj = new StockSpanner();
 * int param_1 = obj.next(price);
 */