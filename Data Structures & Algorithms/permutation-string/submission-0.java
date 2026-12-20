

class Solution {

    public boolean checkInclusion(String s1, String s2) {

        int n = s1.length();
        int m = s2.length();

        if (n > m) return false;

        int[] freq = new int[26];
        int[] window = new int[26];

        // Build frequency of s1
        for (int i = 0; i < n; i++) {
            freq[s1.charAt(i) - 'a']++;
        }

        // Build initial window
        for (int i = 0; i < n; i++) {
            window[s2.charAt(i) - 'a']++;
        }

        // Check initial window
        if (Arrays.equals(freq, window)) {
            return true;
        }

        // Slide the window
        for (int i = n; i < m; i++) {

            // Remove outgoing character
            window[s2.charAt(i - n) - 'a']--;

            // Add incoming character
            window[s2.charAt(i) - 'a']++;

            // Compare frequencies
            if (Arrays.equals(freq, window)) {
                return true;
            }
        }

        return false;
    }
}