import java.util.Scanner;
class Copyarr{

public static void main (String [] args){
Scanner sc = new Scanner(System.in) ;
int size = sc.nextInt();
int [] arr = new int [size];
for (int i =0;i<size;i++){
arr[i] = sc.nextInt();

}
int [] copyarr = new int [arr.length];
for (int i =0;i<arr.length;i++){
copyarr[i] = arr[i];

}
System.out.print("Array 1 :" );
for (int i = 0 ; i<size ; i++){

System.out.print(arr[i]+ " ");

}
System.out.print("\nArray 1 copy:" );
for (int i = 0 ; i<size ; i++){

System.out.print( copyarr[i]+ " " );

}



}

}