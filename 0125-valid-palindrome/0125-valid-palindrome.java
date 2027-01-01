class Solution {
    public boolean isPalindrome(String s) {
        s = s.toLowerCase().replaceAll("[^a-z0-9]", "");
        // Converts a string to lowercase and removes all characters except letters (a-z) and digits (0-9).

        //         []	Character class
        // ^	NOT (when placed at the beginning of [])

        if (s.isEmpty()) {
            return true;
        }
        int n = s.length();
        return fun(0, n, s);
    }

    boolean fun(int i, int n, String str) {
        if (i >= n / 2)
            return true;
        if (str.charAt(i) == str.charAt(n - i - 1))
            return fun(i + 1, n, str); //here 'return' keywrd is must.
        return false;

    }
}