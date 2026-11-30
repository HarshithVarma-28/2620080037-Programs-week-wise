public class Main {
    static int divide(int dividend,int divisor) {
        if(dividend==Integer.MIN_VALUE && divisor==-1) return Integer.MAX_VALUE;
        long a=Math.abs((long)dividend), b=Math.abs((long)divisor), q=0;
        for(int bit=31;bit>=0;bit--) {
            if((a>>bit)>=b) { a-=b<<bit; q|=1L<<bit; }
        }
        if((dividend<0)^(divisor<0)) q=-q;
        return (int)q;
    }
    public static void main(String[] args) { System.out.println(divide(10,3)); }
}