import java.util.*;
public class Main {
 static Map<String,List<Integer>> memo=new HashMap<>();
 static List<Integer> diffWaysToCompute(String s){if(memo.containsKey(s))return memo.get(s);List<Integer> out=new ArrayList<>();for(int i=0;i<s.length();i++){char c=s.charAt(i);if(c=='+'||c=='-'||c=='*'){for(int a:diffWaysToCompute(s.substring(0,i)))for(int b:diffWaysToCompute(s.substring(i+1)))out.add(c=='+'?a+b:c=='-'?a-b:a*b);}}if(out.isEmpty())out.add(Integer.parseInt(s));memo.put(s,out);return out;}
 public static void main(String[] z){List<Integer> a=diffWaysToCompute("2-1-1");Collections.sort(a);System.out.println(a);}
}
