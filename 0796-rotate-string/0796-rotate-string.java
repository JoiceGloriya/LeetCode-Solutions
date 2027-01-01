// class Solution {
//     public boolean rotateString(String s, String goal) {
//         if (goal.length() != s.length())
//             return false;

//         // Brute Force: Stringbuilder rotation
//         // TC: O(N*N)

//         int n = s.length();
// //         StringBuilder sb = new StringBuilder(s); // SC->O(N)

// //         for (int i = 0; i < n; i++) {
// //             char firstChar = sb.charAt(0);
// //             sb.deleteCharAt(0); //takes O(N) -> Shifts remaining characters left
// //             sb.append(firstChar);
// //             if (sb.toString().equals(goal))//TAKES O(N) - Compares characters
// //                 return true;
// //         }
// //         return false;
// // //Sub optimal:
// //         String combined = s + s; //SC -> O(2N)
// //         return combined.contains(goal); // O(n²) worst-case bound
        
//         //optimal approach is based on the wrking of KMP algo

    
// }

class Solution {
    public boolean rotateString(String s, String goal) {
        if (s.length() != goal.length())
            return false;

        String combined = s + s;

        return kmp(combined, goal);
    }

    private boolean kmp(String text, String pattern) {
        int n = text.length();
        int m = pattern.length();

        if (m == 0)
            return true;

        // Step 1: Build LPS array
        int[] lps = new int[m];

        int len = 0;
        int i = 1;

        while (i < m) {
            if (pattern.charAt(i) == pattern.charAt(len)) {
                len++;
                lps[i] = len;
                i++;
            } else {
                if (len != 0) {
                    len = lps[len - 1];
                } else {
                    lps[i] = 0;
                    i++;
                }
            }
        }

        // Step 2: KMP pattern matching
        i = 0;
        int j = 0;

        while (i < n) {
            if (text.charAt(i) == pattern.charAt(j)) {
                i++;
                j++;
            }

            if (j == m)
                return true;

            if (i < n && text.charAt(i) != pattern.charAt(j)) {
                if (j != 0) {
                    j = lps[j - 1];
                } else {
                    i++;
                }
            }
        }

        return false;
    }
}