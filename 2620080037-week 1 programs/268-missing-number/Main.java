public class Main {
    static int missingNumber(int[] nums) {
        int n=nums.length, expected=n*(n+1)/2, actual=0;
        for (int x:nums) actual+=x;
        return expected-actual;
    }
    public static void main(String[] args) {
        System.out.println(missingNumber(new int[]{3,0,1}));
    }
}