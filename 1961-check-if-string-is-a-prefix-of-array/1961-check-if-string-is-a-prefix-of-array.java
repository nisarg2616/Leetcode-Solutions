class Solution {
    public boolean isPrefixString(String s, String[] words) {
       String[] a=new String[words.length];
       a[0]=words[0];
       for(int i=1;i<words.length;i++){
        a[i]=a[i-1]+words[i];
       } 
       for(int i=0;i<words.length;i++){
        if(a[i].equals(s)) return true;
       }
       return false;
    }
}