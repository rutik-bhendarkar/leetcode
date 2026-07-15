class Solution {
    public int gcdOfOddEvenSums(int n) {

        int odd = 0;
        int even = 0;

        for(int i = 1; i <= n; i++) {
            odd += 2 * i - 1;   // 1,3,5,...
            even += 2 * i;      // 2,4,6,...
        }

        return gcd(odd, even);
    }

    private int gcd(int a, int b) {
        while(b != 0) {
            int temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }
}