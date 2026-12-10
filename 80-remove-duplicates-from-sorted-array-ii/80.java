

class Solution {
    public int removeDuplicates(int[] n) {
        int i = 0;
        for (int x : n) {
            if (i < 2 || x > n[i - 2]) {
                n[i++] = x;
            }
        }
        return i;
    }
}
