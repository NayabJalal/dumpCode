package dsa.numberSystem;

class Reverse {
    public int reverse(int x) {
        int ans = 0;

        while (x != 0) {  // Works for both positive & negative numbers
            int rem = x % 10;
            x = x / 10;

            // Check for integer overflow before multiplying by 10
            if (ans > Integer.MAX_VALUE / 10 || ans < Integer.MIN_VALUE / 10) {
                return 0; // Return 0 if overflow occurs
            }

            ans = ans * 10 + rem;
        }
        return ans;
    }

    public static void main(String[] args) {
        Reverse sol = new Reverse();
        System.out.println(sol.reverse(123));   // Output: 321
        System.out.println(sol.reverse(-123));  // Output: -321
        System.out.println(sol.reverse(1534236469)); // Output: 0 (overflow case)
    }
}
