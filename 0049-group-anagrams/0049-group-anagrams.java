class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        HashMap<String,List<String>> ana = new HashMap<>();
        for(String str:strs){
            char[] ch = str.toCharArray();
            Arrays.sort(ch);
            String string = new String(ch);
            if(!ana.containsKey(string)){
                ana.put(string,new ArrayList<>());
            }
            ana.get(string).add(str);
        }
        return new ArrayList<>(ana.values());
    }
}