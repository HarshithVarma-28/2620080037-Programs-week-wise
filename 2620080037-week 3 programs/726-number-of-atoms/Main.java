import java.util.*;
public class Main {
 static String countOfAtoms(String f){TreeMap<String,Integer> m=parse(f,new int[]{0});StringBuilder b=new StringBuilder();for(String k:m.keySet()){b.append(k);if(m.get(k)>1)b.append(m.get(k));}return b.toString();}
 static TreeMap<String,Integer> parse(String s,int[] i){TreeMap<String,Integer> m=new TreeMap<>();while(i[0]<s.length()&&s.charAt(i[0])!=')'){if(s.charAt(i[0])=='('){i[0]++;TreeMap<String,Integer> sub=parse(s,i);i[0]++;int n=number(s,i);for(String k:sub.keySet())m.merge(k,sub.get(k)*n,Integer::sum);}else{int st=i[0]++;while(i[0]<s.length()&&Character.isLowerCase(s.charAt(i[0])))i[0]++;String k=s.substring(st,i[0]);m.merge(k,number(s,i),Integer::sum);}}return m;}
 static int number(String s,int[] i){int st=i[0],v=0;while(i[0]<s.length()&&Character.isDigit(s.charAt(i[0])))v=v*10+s.charAt(i[0]++)-'0';return st==i[0]?1:v;}
 public static void main(String[] z){System.out.println(countOfAtoms("K4(ON(SO3)2)2"));}
}
