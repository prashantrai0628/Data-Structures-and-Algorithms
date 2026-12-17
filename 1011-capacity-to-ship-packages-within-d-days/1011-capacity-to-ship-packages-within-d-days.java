class Solution {
    public int shipWithinDays(int[] weights, int days) {
        long min = 0;
        long max = 0;

        for ( int w : weights){
            min = Math.max(min,w);
            max += w;
        }

        int ans = -1;
        while( min<=max){
            long mid = min + (max - min)/2;
            if(ismatch(weights,mid,days)){
                ans = (int)mid;
                max = mid-1;
            }
            else {
                min = mid+1;
            }
        }
    return ans; 
    }

    private boolean ismatch(int[] weights, long mid,  int days){
        int day =1;
        int weight =0;
        for( int w : weights){
            weight += w;
            if(weight>mid){
                weight = w;
                day++;
            }
            if ( day>days){
                return false;
            }
        }
    return true ;
    }
}