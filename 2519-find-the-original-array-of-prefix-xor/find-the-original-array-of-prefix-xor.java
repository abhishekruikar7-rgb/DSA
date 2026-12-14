class Solution {
    public int[] findArray(int[] pref) {
        // Intuition: right to left, pref[i - 1] is still unchanged when we need it
        int n = pref.length;
        for (int i = n - 1; i > 0; i--) {
            pref[i] ^= pref[i - 1];
        }
        return pref;
    }
}