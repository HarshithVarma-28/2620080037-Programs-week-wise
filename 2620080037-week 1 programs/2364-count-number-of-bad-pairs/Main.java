import java.util.*;
public class Main {
    static long countBadPairs(int[] nums) {
        Map<Integer,Long> freq=new HashMap<>(); long good=0,n=nums.length;
        for(int i=0;i<nums.length;i++) {
            int key=nums[i]-i;
            long f=freq.getOrDefault(key,0L);
            good+=f; freq.put(key,f+1);
        }
        return n*(n-1)/2-good;
    }
    public static void main(String[] args) {
        System.out.println(countBadPairs(new int[]{4,1,3,3}));
    }
}