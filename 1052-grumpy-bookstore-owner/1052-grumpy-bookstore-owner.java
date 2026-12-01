class Solution {
    public int maxSatisfied(int[] cus, int[] gr, int min) {
        int sum=0;
        for(int i=0;i<cus.length;i++){
            if(gr[i]==0){
                sum+=cus[i];
            }
        }
        int maxsum=0;
        for(int i=0;i<min;i++){
            if(gr[i]==1){   
                maxsum+=cus[i];
            }
        }
        int max=maxsum;
        for(int i=min;i<cus.length;i++){
            if(gr[i]==1){
                maxsum=maxsum+cus[i];
            }
            if(gr[i-min]==1){
                maxsum-=cus[i-min];
            }
            max=Math.max(max,maxsum);
        }
        return sum+max;
    }
}