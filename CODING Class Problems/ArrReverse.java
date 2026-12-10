import java.util.Scanner;
public class ArrReverse {
    public static void main(String[] args) {
	Scanner sc = new Scanner (System.in);
	int a = sc.nextInt();
        int[] oldArray = new int [a];
        int[] newArray = new int[a];
        
        int j = oldArray[a] - 1; 
        for (int i = 0; i < oldArray.length; i++) {
            newArray[j] = oldArray[i]; 
            j--;  

        System.out.println("Reverse of Array" + newArray[j]);                     
        }
        
    }
}
