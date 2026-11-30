import java.util.*;
public class Main {
 static Boolean predictTheWinner(int[] a){int n=a.length;int[][] dp=new int[n][n];for(int i=0;i<n;i++)dp[i][i]=a[i];for(int len=2;len<=n;len++)for(int l=0;l+len<=n;l++){int r=l+len-1;dp[l][r]=Math.max(a[l]-dp[l+1][r],a[r]-dp[l][r-1]);}return dp[0][n-1]>=0;}
 public static void main(String[] z){System.out.println(predictTheWinner(new int[]{1,5,2}));}
}
