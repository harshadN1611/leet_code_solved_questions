class Solution {
    public int climbStairs(int n) {
        if (n <= 2){
            return n;
        }

        int a = 1;
        int b = 2;

        int count = 3;

        while (count <= n){
            int temp = b;
            b = a + b;
            a = temp;
            count++;
        }
        return b;
    }
}