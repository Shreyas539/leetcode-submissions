class Solution {
    public int longestConsecutive(int[] nums) {
        
        int n = nums.length;
        if(n==0) return 0;
        int ans=1;
        HashSet<Integer> set = new HashSet<>();

        for(int num:nums){
            set.add(num);
        }
        for(int i:set){
            int curlen = 1;
            if(!set.contains(i-1)){
                while(set.contains(i+1)){
                    curlen++;
                    i+=1;
                }
            }
            ans = Math.max(ans,curlen);
        }


        return ans;
    }
}