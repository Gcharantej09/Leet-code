class Solution {
    public int maximumPossibleSize(int[] nums) {
        Stack<Integer> s = new Stack<>();
        for (int i : nums) {
            if (s.isEmpty()) {
                s.push(i);
            } else if (s.peek() <= i) {
                s.push(i);
            }
        }
        return s.size();
    }
}