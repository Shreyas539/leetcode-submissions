class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {
        int maxlen = 0;
        int cur=0;
        for(int i:nums){
            if(i==1){
                cur++;
                maxlen = Math.max(maxlen,cur);
            }else{
                cur=0;
            }
        }
        return maxlen;
    }
}