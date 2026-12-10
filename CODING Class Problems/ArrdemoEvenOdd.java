import java.util.Scanner;
class ArrdemoEvenOdd{

public static void main(String[]args){

Scanner sc = new Scanner (System.in);
int size = sc.nextInt();
int[] a = new int[size];
for (int i = 0 ; i<size; i++)//size == Arr.length.
{
a[i] = sc.nextInt();
 // -- the loop runs for 5 times == size of the array.
// the no.of times loop executes == size of the array.
}
for (int i = 0 ; i<size; i++){

if ( a[i] % 2 == 0 ){
System.out.println( a[i] + " " + "the Array elements are even");
}
else {
System.out.println( a[i] + " " + "the Array elements are odd");
}
}
}

}