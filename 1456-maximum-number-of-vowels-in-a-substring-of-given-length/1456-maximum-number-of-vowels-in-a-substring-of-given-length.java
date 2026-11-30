class Solution {
    public int maxVowels(String s, int k) {
        int vowels = 0;
        int maxVowels = 0;
        int left = 0;
        for (int right = 0; right < s.length(); right++) {
            if (isV(s.charAt(right))) {
                vowels++;
            }
            if (right - left + 1 > k) {
                if (isV(s.charAt(left))) {
                    vowels--;
                }
                left++;
            }
            maxVowels = Math.max(maxVowels, vowels);
        }
        return maxVowels;
    }   
    static boolean isV(char ch){
        if(ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u'){
            return true;
        }
        return false;
    }
}