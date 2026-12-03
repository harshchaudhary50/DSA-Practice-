class Solution {
    public long sumAndMultiply(int n) {
        long sum =0;
        long num =0;
        long p=1;
        while(n>0){
            int digit = n%10;
            if (digit != 0) {
                sum += digit;
                num += digit * p;
                p*= 10;
            }
            n /= 10;
        }
        return sum*num;
    }
}