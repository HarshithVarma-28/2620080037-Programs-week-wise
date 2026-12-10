import java.util.Scanner;
class Arrrr{

public static void main(String[]args){

Scanner sc = new Scanner (System.in);
int size1 = sc.nextInt();
int size2 = sc.nextInt();
int size3 = size1 + size2;
int[] a1 = new int[size1];
int[] a2 = new int[size2];
int[] a3 = new int [size3];

System.out.println("Arr 1 is ");
for (int i = 0 ; i<size1; i++)
{
a1[i] = sc.nextInt();
}

System.out.println("Arr 2  is");
for (int j = 0 ; j<size2; j++)
{
a2[j] = sc.nextInt();


}
for (int i = 0 ; i<size1; i++)
{
a3[i] = a1[i];


for (int j = 0 ; j<size2; j++)
{
a3[j] = a2[j];

j++;
}
i++;
}
for (int i= 0; i<size3 ; i++){
System.out.print(a3[i] +" ");
}




}
}