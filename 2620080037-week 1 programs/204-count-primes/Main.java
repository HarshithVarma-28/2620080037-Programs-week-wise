import java.util.*;
public class Main {
    static int countPrimes(int n) {
        if(n<=2) return 0;
        boolean[] composite=new boolean[n];
        for(int p=2;p*p<n;p++) if(!composite[p])
            for(int j=p*p;j<n;j+=p) composite[j]=true;
        int count=0;
        for(int i=2;i<n;i++) if(!composite[i]) count++;
        return count;
    }
    public static void main(String[] args) {
        System.out.println(countPrimes(10));
    }
}