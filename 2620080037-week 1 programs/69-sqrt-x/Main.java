public class Main {
    static int mySqrt(int x) {
        long lo=0, hi=x;
        while(lo<=hi) {
            long mid=(lo+hi)/2;
            if(mid*mid<=x) lo=mid+1; else hi=mid-1;
        }
        return (int)hi;
    }
    public static void main(String[] args) {
        System.out.println(mySqrt(8));
    }
}