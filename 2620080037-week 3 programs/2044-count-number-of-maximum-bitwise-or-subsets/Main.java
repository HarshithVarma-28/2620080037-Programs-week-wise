public class Main {
 static int countMaxOrSubsets(int[] a){int max=0;for(int x:a)max|=x;return dfs(a,0,0,max);}
 static int dfs(int[] a,int i,int v,int max){if(i==a.length)return v==max?1:0;return dfs(a,i+1,v|max,max)+dfs(a,i+1,v,max);}
 public static void main(String[] z){System.out.println(countMaxOrSubsets(new int[]{3,1}));}
}
