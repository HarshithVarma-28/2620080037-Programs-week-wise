public class Main {
 static boolean canReach(int[] a,int start){boolean[] seen=new boolean[a.length];return dfs(a,start,seen);}
 static boolean dfs(int[] a,int i,boolean[] seen){if(i<0||i>=a.length||seen[i])return false;if(a[i]==0)return true;seen[i]=true;return dfs(a,i+a[i],seen)||dfs(a,i-a[i],seen);}
 public static void main(String[] z){System.out.println(canReach(new int[]{4,2,3,0,3,1,2},5));}
}
