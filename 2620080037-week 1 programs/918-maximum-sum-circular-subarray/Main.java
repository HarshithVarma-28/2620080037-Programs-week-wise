public class Main {
    static int maxSubarraySumCircular(int[] a) {
        int total=0, maxEnd=0,maxSum=a[0],minEnd=0,minSum=a[0];
        for(int x:a) {
            maxEnd=Math.max(x,maxEnd+x); maxSum=Math.max(maxSum,maxEnd);
            minEnd=Math.min(x,minEnd+x); minSum=Math.min(minSum,minEnd);
            total+=x;
        }
        return maxSum<0 ? maxSum : Math.max(maxSum,total-minSum);
    }
    public static void main(String[] args) {
        System.out.println(maxSubarraySumCircular(new int[]{1,-2,3,-2}));
    }
}