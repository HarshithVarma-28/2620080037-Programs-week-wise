import java.util.*;
public class Main {
    static boolean containsNearbyDuplicate(int[] nums,int k) {
        Map<Integer,Integer> last=new HashMap<>();
        for(int i=0;i<nums.length;i++) {
            if(last.containsKey(nums[i]) && i-last.get(nums[i])<=k) return true;
            last.put(nums[i],i);
        }
        return false;
    }
    public static void main(String[] args) {
        System.out.println(containsNearbyDuplicate(new int[]{1,2,3,1},3));
    }
}