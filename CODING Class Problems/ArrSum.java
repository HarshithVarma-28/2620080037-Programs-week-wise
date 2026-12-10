import java.util.Scanner;
class Arrdemo{

public static void main(String[]args){

Scanner sc = new Scanner (System.in);
int size = sc.nextInt();
int[] a = new int[size];
int sum =0;
for (int i = 0 ; i<size; i++)//size == Arr.length.
{
a [i] = sc.nextInt();
 // -- the loop runs for 5 times == size of the array.
// the no.of times loop executes == size of the array.
}
for (int i = 0 ; i<size; i++){
sum = sum + a[i];

}
System.out.println("The sum of the array elements is :" + sum + " ");

}

}