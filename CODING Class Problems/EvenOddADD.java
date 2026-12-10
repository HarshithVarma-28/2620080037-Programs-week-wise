import java.util.Scanner;
class EvenOddADD{

public static void main (String [] args){
Scanner sc = new Scanner(System.in);
int size = sc.nextInt();
int [] arr = new int [size];

int EvenSum = 0;
int OddSum = 0;
System.out.print("The Array is :");
for (int i =0 ; i<arr.length;i++){
arr[i]= sc.nextInt();
}
System.out.print("The Array is :");
for (int i =0 ; i<arr.length;i++){
System.out.print(arr[i]+" ");
}

for (int i =0;i<size ; i++){
if (arr[i] % 2 == 0){
EvenSum += arr[i];
}
else {
OddSum += arr[i];
}

}
System.out.println(" ");
System.out.println("The Sum of Even Elements :" + EvenSum);

System.out.println("The Sum of Odd Elements : " + OddSum);


}

}