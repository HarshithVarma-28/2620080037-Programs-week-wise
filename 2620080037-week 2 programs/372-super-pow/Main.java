public class Main {
    static final int MOD=1337;
    static int superPow(int a,int[] b) {
        int result=1;
        for(int digit:b) result=modPow(result,10)*modPow(a,digit)%MOD;
        return result;
    }
    static int modPow(int a,int e) {
        int r=1; a%=MOD;
        while(e>0) { if((e&1)==1) r=r*a%MOD; a=a*a%MOD; e>>=1; }
        return r;
    }
    public static void main(String[] args) { System.out.println(superPow(2,new int[]{3})); }
}