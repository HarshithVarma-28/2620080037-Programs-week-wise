public class Main {
    static int maxSubArray(int[] a) {
        int best=a[0], current=a[0];
        for (int i=1;i<a.length;i++) {
            current=Math.max(a[i],current+a[i]);
            best=Math.max(best,current);
        }
        return best;
    }
    public static void main(String[] args) {
        System.out.println(maxSubArray(new int[]{-2,1,-3,4,-1,2,1,-5,4}));
    }
}