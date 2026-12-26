class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        int[] arr = new int[100];
        List<Integer> ans = new ArrayList<>();
        Map<Integer,Integer> map = new HashMap<>();

        for(int bulb:bulbs){
            map.put(bulb,map.getOrDefault(bulb,0)+1);
        }

        map.forEach((key,value)->{
            if(value%2!=0){
                ans.add(key);
            }
        });
        Collections.sort(ans);
        return ans;
    }
}