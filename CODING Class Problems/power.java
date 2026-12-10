import java.util.Scanner;
class power {
    public static void main (String [] args){
	Scanner sc = new Scanner (System.in);
    int p = myPow(a,b);
	System.out.println(p);
    }
    public int myPow( int  x, int n) {
        Scanner sc = new Scanner (System.in);
        int a = sc.nextInt();
	    int b = sc.nextInt();
        a=x;
        b=n;
        if (n==0){
            return 1;
        }
        else {
            return x*myPow(x , n-1);
        }
    }
}
