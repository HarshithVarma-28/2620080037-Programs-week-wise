public class Main {
 static boolean checkPowersOfThree(int n){while(n>0){if(n%3==2)return false;n/=3;}return true;}
 public static void main(String[] z){System.out.println(checkPowersOfThree(12));}
}
