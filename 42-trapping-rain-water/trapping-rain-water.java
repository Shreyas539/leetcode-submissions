class Solution {
    public int trap(int[] height) {
        int n = height.length;

        int lmax = height[0];
        int rmax = height[n-1];

        int left = 0,right=n-1;
        int ans=0;
        while(left<right){
            lmax = Math.max(lmax,height[left]);
            rmax = Math.max(rmax,height[right]);

            if(lmax<rmax){
                ans+=lmax-height[left];
                left++;
            }else{
                ans+=rmax-height[right];
                right--;
            }
        }
        return ans;
    }
}