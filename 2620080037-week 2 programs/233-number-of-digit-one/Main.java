public class Main {
    static int countDigitOne(int n) {
        long count=0;
        for(long factor=1;factor<=n;factor*=10) {
            long lower=n%factor, current=(n/factor)%10, higher=n/(factor*10);
            if(current==0) count+=higher*factor;
            else if(current==1) count+=higher*factor+lower+1;
            else count+=(higher+1)*factor;
        }
        return (int)count;
    }
    public static void main(String[] args) { System.out.println(countDigitOne(13)); }
}