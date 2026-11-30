import java.util.*;
public class Main {
 static void reverse(char[] a,int l,int r){ if(l>=r)return; char t=a[l];a[l]=a[r];a[r]=t;reverse(a,l+1,r-1); }
 public static void main(String[] z){ char[] a="hello".toCharArray();reverse(a,0,a.length-1);System.out.println(Arrays.toString(a)); }
}
