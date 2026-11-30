import java.util.*;
public class Main {
 static boolean parseBoolExpr(String s){Deque<Character> st=new ArrayDeque<>();for(char c:s.toCharArray()){if(c==')'){List<Character> vals=new ArrayList<>();while(!st.isEmpty()&&st.peek()!='(')vals.add(st.pop());st.pop();char op=st.pop();boolean v=op=='&';if(op=='!')v=vals.get(0)=='f';else for(char x:vals)if(op=='&'&&x=='f')v=false;else if(op=='|'&&x=='t')v=true;st.push(v?'t':'f');}else if(c!=',' )st.push(c);}return st.pop()=='t';}
 public static void main(String[] z){System.out.println(parseBoolExpr("|(&(t,f,t),!(t))"));}
}
