class Solution {
    public int minimumRecolors(String b, int k) {
        if(b.length()<k) return 0;
        int q=0;
        for(int i=0;i<k;i++){
            char ch=b.charAt(i);
            if(ch=='W'){
                q++;
            }
        }
        int min=q;
        for(int i=k;i<b.length();i++){
            char ch=b.charAt(i);
            if(ch=='W'){
                q++;
            }
            if (b.charAt(i - k) == 'W') {
                q--;
            }
            min=Math.min(min,q);
        }
        return min;
    }
}