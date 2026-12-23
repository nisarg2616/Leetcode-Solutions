class Solution {
    public int calculateScore(String word, String chars, int[] limits) {
        int[] f=new int[26];
        int c=0;
        for(char ch:word.toCharArray()){
            f[ch-'a']++;
        }
        for(int i=0;i<chars.length();i++){
            char ch=chars.charAt(i);
            c+=Math.min(limits[i],f[ch-'a']);
        }
        return c;
    }
}