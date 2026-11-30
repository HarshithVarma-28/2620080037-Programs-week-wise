public class Main {
    static final long MOD=1_000_000_007L;
    static long pow(long a,long e) {
        long r=1;
        while(e>0) { if((e&1)==1) r=r*a%MOD; a=a*a%MOD; e>>=1; }
        return r;
    }
    static int monkeyMove(int n) { return (int)((pow(2,n)-2+MOD)%MOD); }
    public static void main(String[] args) { System.out.println(monkeyMove(3)); }
}