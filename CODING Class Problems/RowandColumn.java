import java.util.*;
class RowandColumn{
public static void main(String[] args) {
    Scanner sc = new Scanner (System.in);
    int r1 = sc.nextInt();
    int c1 = sc.nextInt();
    int [][] arr = new int [r1][c1];
    for (int i = 0; i < arr.length; i++) {
        for (int j = 0; j < arr.length; j++) {
            arr[i][j] = sc.nextInt();
            
        }
        
    }
    

    for (int i = 0; i <r1; i++) {
        int row = 0;
        for (int j = 0; j < c1; j++) {
            row+=arr[i][j];  
        }
        System.out.println("The Sum of row elements " +(i+1)+ ": "+ row + " ");
        
    }
   System.out.println("The Column Sum");

    for (int j = 0; j <c1; j++) {
        int column = 0;
        for (int i = 0; i < r1; i++) {
            column+=arr[i][j];  
        }
        System.out.println("The Sum of row elements " +(j+1)+ ": "+ column + " ");
        
    }


}


}