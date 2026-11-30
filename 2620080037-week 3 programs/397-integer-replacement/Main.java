import java.util.*;
public class Main {
 static Map<Long,Integer> memo=new HashMap<>();
 static int integerReplacement(int n){return solve(n);}
 static int solve(long n){if(n==1)return 0;if(memo.containsKey(n))return memo.get(n);int ans=(n%2==0)?1+solve(n/2):2+Math.min(solve((n-1)/2),solve((n+1)/2));memo.put(n,ans);return ans;}
 public static void main(String[] z){System.out.println(integerReplacement(8));}
}
