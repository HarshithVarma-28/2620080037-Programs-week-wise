public class Main {
 static int findTheWinner(int n,int k){int x=0;for(int i=1;i<=n;i++)x=(x+k)%i;return x+1;}
 public static void main(String[] z){System.out.println(findTheWinner(5,2));}
}
