class Solution {
    public boolean makeEqual(String[] words) {
        
        Map<Character,Integer> map =  new HashMap<>();

        for(int i=0;i<words.length;i++){
            for(int j = 0;j<words[i].length();j++){
                char ch = words[i].charAt(j);
                map.put(ch,map.getOrDefault(ch,0)+1);
            }
        }

        for(Map.Entry<Character,Integer> m : map.entrySet()){
            if(m.getValue() % words.length != 0){
                return false;
            }
        }
        return true;
    }
}