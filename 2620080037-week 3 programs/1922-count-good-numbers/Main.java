public class Main {
 static final long MOD=1_000_000_007L;
 static long pow(long a,long e){long r=1;while(e>0){if((e&1)==1)r=r*a%MOD;a=a*a%MOD;e>>=1;}return r;}
 static int countGoodNumbers(long n){long even=(n+1)/2,odd=n/2;return (int)(pow(5,even)*pow(4,odd)%MOD);}
 public static void main(String[] z){System.out.println(countGoodNumbers(4));}
}
