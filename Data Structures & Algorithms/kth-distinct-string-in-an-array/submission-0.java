class Solution {
    public String kthDistinct(String[] arr, int k) {
        HashMap<String,Integer> map  = new HashMap<>();

        for(String d:arr){
            map.put(d,map.getOrDefault(d,0)+1);
        }

        for(String d:arr){
            if(map.get(d) == 1){// distinct ahe ka ? unique

                k--;
                if(k==0)
                return d;
            }
        }
        return "";    
    }
}