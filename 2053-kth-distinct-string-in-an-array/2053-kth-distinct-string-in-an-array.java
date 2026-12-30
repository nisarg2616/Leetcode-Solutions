class Solution {
    public String kthDistinct(String[] arr, int k) {
        Map<String,Integer> res=new HashMap<>();
        for(String s:arr){
            res.put(s,res.getOrDefault(s,0)+1); 
        }
        for(String s:arr){
            if(res.get(s)==1) k--;
            if(k==0) return s;
        }
        return "";
    }
}