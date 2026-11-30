import java.util.*;
public class Main {
    static int[] closestPrimes(int left,int right) {
        boolean[] composite=new boolean[right+1];
        for(int p=2;p*p<=right;p++) if(!composite[p])
            for(int j=p*p;j<=right;j+=p) composite[j]=true;
        int prev=-1,best=Integer.MAX_VALUE,a=-1,b=-1;
        for(int x=Math.max(2,left);x<=right;x++) if(!composite[x]) {
            if(prev!=-1 && x-prev<best) { best=x-prev; a=prev; b=x; }
            prev=x;
        }
        return new int[]{a,b};
    }
    public static void main(String[] args) {
        System.out.println(Arrays.toString(closestPrimes(10,19)));
    }
}