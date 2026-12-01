class Solution {
    public int maxScore(int[] car, int k) {
        int e= car.length-k;
        int sum=0;
        for(int i=0;i<e;i++){
            sum+=car[i];
        }
        int min=sum;
        for(int i=e;i<car.length;i++){
            sum+=car[i]-car[i-e];
            min=Math.min(min,sum);
        }
        int maxs=0;
        for(int i=0;i<car.length;i++){
            maxs+=car[i];
        }
        return maxs-min;
    }
}