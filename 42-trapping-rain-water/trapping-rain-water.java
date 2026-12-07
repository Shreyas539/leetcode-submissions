class Solution {
    public int trap(int[] height) {
        int n = height.length;

        int[] lmaxarr = new int[n];
        int[] rmaxarr = new int[n];
        lmaxarr[0] = height[0];
        rmaxarr[n-1]=height[n-1];
        
        int lmax = height[0];
        int rmax = height[n-1];
        for(int i=1;i<n;i++){
            lmaxarr[i] = Math.max(lmaxarr[i-1],height[i]);
        }

        for(int i=n-2;i>=0;i--){
            rmaxarr[i] = Math.max(rmaxarr[i+1],height[i]);
        }
        int ans = 0;
        for(int i=0;i<n;i++){
            ans += Math.max(0,Math.min(lmaxarr[i],rmaxarr[i])-height[i]);
        }


        return ans;
    }
}