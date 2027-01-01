class Solution {

    int reverse(int n) {
        int rev = 0;

        while(n > 0) {
            int rem = n % 10;
            rev = (rev * 10) + rem;
            n /= 10;
        }
        return rev;
    }

    public boolean isPalindrome(int x) {
        int rev = reverse(x);
        if(rev == x) return true;
        return false;
    }
}