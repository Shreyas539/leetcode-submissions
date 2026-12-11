class Solution {
    public int shipWithinDays(int[] weights, int days) {
        int mincap = 0;
        int maxcap =0;

        for(int i:weights){
            mincap = Math.max(mincap,i);
            maxcap+=i;
        }

        while(mincap<maxcap){
            int mid = mincap + (maxcap-mincap)/2;

            int sum=0;
            int daysReq = 1;
            for(int i:weights){
                if(sum+i>mid){
                    sum=0;
                    daysReq++;
                }
                sum+=i;
            }

            if(daysReq>days){
                mincap = mid+1;
            }else{
                maxcap = mid;
            }
        }
        return mincap;
    }
}