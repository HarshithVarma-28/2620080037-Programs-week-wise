public class Main {
    static int numIdenticalPairs(int[] nums) {
        int[] freq=new int[101]; int pairs=0;
        for(int x:nums) { pairs+=freq[x]; freq[x]++; }
        return pairs;
    }
    public static void main(String[] args) {
        System.out.println(numIdenticalPairs(new int[]{1,2,3,1,1,3}));
    }
}