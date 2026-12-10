import java.util.Scanner;
class Diag {
public static void main(String[] args) {
    Scanner sc = new Scanner (System.in);
    int r1=sc.nextInt();
    int c1=sc.nextInt();
    int [][]arr  =new int [r1][c1];
    for(int i=0;i<r1;i++){
        for (int j = 0; j <c1 ; j++) {
          arr [i][j] = sc.nextInt();
        }
    }
    int sum = 0;
    for (int i = 0; i <r1; i++) {
        for (int j = 0; j < c1; j++) {
            if (i==j){
               sum = sum + arr[i][j] ;
            }
        }
        
    }
    System.out.println("The Sum of the Diagonal Elements is :" + sum);
    


}
}