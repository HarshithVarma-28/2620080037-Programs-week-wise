public class Main {
    static double myPow(double x,int n) {
        long e=n; if(e<0) { x=1/x; e=-e; }
        double ans=1;
        while(e>0) { if((e&1)==1) ans*=x; x*=x; e>>=1; }
        return ans;
    }
    public static void main(String[] args) { System.out.println(myPow(2.0,10)); }
}