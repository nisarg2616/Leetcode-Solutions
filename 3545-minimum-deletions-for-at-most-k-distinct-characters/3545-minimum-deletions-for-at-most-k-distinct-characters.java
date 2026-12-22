class Solution {
    public int minDeletion(String s, int k) {
        int[] f=new int[26];
        for(char ch:s.toCharArray()){
            f[ch-'a']++;
        }
        Arrays.sort(f);
        return Arrays.stream(f, 0, 26 - k).sum();
    }
}