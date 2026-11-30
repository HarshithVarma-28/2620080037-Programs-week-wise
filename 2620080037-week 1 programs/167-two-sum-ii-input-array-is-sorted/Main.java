import java.util.*;
public class Main {
    static int[] twoSum(int[] a,int target) {
        int l=0,r=a.length-1;
        while(l<r) {
            int s=a[l]+a[r];
            if(s==target) return new int[]{l+1,r+1};
            if(s<target) l++; else r--;
        }
        return new int[0];
    }
    public static void main(String[] args) {
        System.out.println(Arrays.toString(twoSum(new int[]{2,7,11,15},9)));
    }
}