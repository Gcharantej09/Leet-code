class Solution {
    public String replaceDigits(String s) {
        char[] t = s.toCharArray();
        for (int i = 0; i < t.length; i++) {
            if (t[i] < 65) {
                t[i] = (char) (t[i - 1] + t[i] - 48);
            }
        }
        return new String(t);
    }
}