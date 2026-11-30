import java.util.*;
public class Main {
    static List<Integer> findDisappearedNumbers(int[] nums) {
        for(int x:nums) { int i=Math.abs(x)-1; if(nums[i]>0) nums[i]=-nums[i]; }
        List<Integer> ans=new ArrayList<>();
        for(int i=0;i<nums.length;i++) if(nums[i]>0) ans.add(i+1);
        return ans;
    }
    public static void main(String[] args) {
        System.out.println(findDisappearedNumbers(new int[]{4,3,2,7,8,2,3,1}));
    }
}