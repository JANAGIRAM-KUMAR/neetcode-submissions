class Solution {
    public int uniqueMorseRepresentations(String[] words) {
        String[] code = {".-","-...","-.-.","-..",".","..-.","--.","....","..",".---","-.-",".-..","--","-.","---",".--.","--.-",".-.","...","-","..-","...-",".--","-..-","-.--","--.."};
        Map<String, Integer> map = new HashMap<>();
        for(String w : words){
            StringBuilder sb = new StringBuilder();
            int len = w.length();
            for(int i = 0; i < len; i++){
                char c = w.charAt(i);
                sb.append(code[c-'a']);
            }
            String s = sb.toString();
            map.put(s, map.getOrDefault(s,0)+1);
        }

        return map.size();
    }
}
