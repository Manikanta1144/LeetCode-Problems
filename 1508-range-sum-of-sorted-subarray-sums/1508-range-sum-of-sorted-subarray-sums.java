class Solution {
    public int rangeSum(int[] nums, int n, int left, int right) {
        int[] a = new int[n*(n+1)/2];
        int x=0;
        for(int i=0;i<n;i++){
            int sum=0;
            for(int j=i;j<n;j++){
                sum+=nums[j];
                a[x++]=sum;
            }
        }
        Arrays.sort(a);
        long res=0;
        long M = 1000000007;
        for(int i=left-1;i<right;i++){
            res=(res+a[i])%M;
        }
        return (int)(res%M);
    }
}