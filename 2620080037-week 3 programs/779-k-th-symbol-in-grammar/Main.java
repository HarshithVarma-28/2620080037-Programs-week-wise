public class Main {
 static int kthGrammar(int n,int k){if(n==1)return 0;return (k%2==0)?1-kthGrammar(n-1,(k+1)/2):kthGrammar(n-1,(k+1)/2);}
 public static void main(String[] z){System.out.println(kthGrammar(4,5));}
}
