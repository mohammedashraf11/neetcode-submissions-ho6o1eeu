class Solution {
    public boolean isAnagram(String s, String t) {
        HashMap<Character,Integer> set  = new HashMap<>();
        HashMap<Character,Integer> set2 = new HashMap<>();
        if(s.length()!=t.length()){
            return false;
        }
        for(int i=0;i<s.length();i++){
            set.put(s.charAt(i),set.getOrDefault(s.charAt(i),0)+1);
        }
        for(int j=0;j<t.length();j++){
            set2.put(t.charAt(j),set2.getOrDefault(t.charAt(j),0)+1);
        }
        return set2.equals(set);
        
    }
}
