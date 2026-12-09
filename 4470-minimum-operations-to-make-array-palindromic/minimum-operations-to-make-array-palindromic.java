class Solution {
    int[] parent;

    public int minOperations(int[] nums) {
        int n = nums.length;
        Map<Integer,Integer> map = new HashMap<>();

        for(int num:nums){
            if(!map.containsKey(num)){
                int idx = map.size();
                map.put(num,idx);
            }
        }

        parent = new int[map.size()];

        for(int i=0;i<parent.length;i++){
            parent[i] = i;
        }
        int merges = 0;
        for(int i=0;i<n/2;i++){
            if(nums[i] != nums[n-1-i]){
                if(union(map.get(nums[i]),map.get(nums[n-1-i]))){
                    merges++;
                }
            }
        }
        return merges;
    }
    private boolean union(int a,int b){
        int parentA = find(a);
        int parentB = find(b);

        if(parentA==parentB){
            return false;
        }else{
            parent[parentB] = parentA;
        }
        return true;
    }
    private int find(int x){
        if(parent[x]==x){
            return x;
        }
        return parent[x] = find(parent[x]);
    }
}