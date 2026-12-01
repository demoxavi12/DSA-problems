class Solution {
    private long gcd(long x,long y){
            return y==0 ? x : gcd(y,x%y);
        }
        private long lcm(long x,long y){
            return x /gcd(x,y) * y;
        }
    public int nthUglyNumber(int n, int a, int b, int c) {
        
        long A = a,B=b,C=c;

        long ab = lcm(A,B);
        long ac = lcm(A,C);
        long bc = lcm(B,C);
        long abc = lcm(ab,C);
        
        long low=1;
        long high = 2000000000L;
        while(low<high){
            long mid = low + (high-low)/2;
            long count = (mid/A)+(mid/B)+(mid/C)
                        - (mid/ab)-(mid/bc)-(mid/ac)
                        + (mid/abc);
            if(count>=n)high=mid;
            else low = mid+1;

        }
    return (int)low;
    }
}