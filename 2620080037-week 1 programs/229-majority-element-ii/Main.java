import java.util.*;
public class Main {
    static List<Integer> majorityElement(int[] nums) {
        int a=0,b=1,ca=0,cb=0;
        for(int x:nums) {
            if(x==a) ca++;
            else if(x==b) cb++;
            else if(ca==0) { a=x; ca=1; }
            else if(cb==0) { b=x; cb=1; }
            else { ca--; cb--; }
        }
        ca=cb=0;
        for(int x:nums) { if(x==a) ca++; else if(x==b) cb++; }
        List<Integer> ans=new ArrayList<>();
        if(ca>nums.length/3) ans.add(a);
        if(cb>nums.length/3) ans.add(b);
        return ans;
    }
    public static void main(String[] args) {
        System.out.println(majorityElement(new int[]{3,2,3}));
    }
}