class Solution {
    public String minRemoveToMakeValid(String s) {
        Deque<Character> st = new ArrayDeque<>();
        Deque<Integer> indices = new ArrayDeque<>();
        int idx = 0;
        for(char c : s.toCharArray()){
            if(Character.isLetter(c)){idx++; continue; }
            if(!st.isEmpty() && st.peek() == '(' && c == ')'){
                st.pop();
                indices.pop();
                idx++;
            } else if(c == '('){
                st.push(c);
                indices.push(idx++);
            } else if(c == ')'){
                st.push(c);
                indices.push(idx++);
            }
        }

        StringBuilder sb = new StringBuilder();
        for(int i = 0; i < s.length(); i++){
            if(indices.contains(i)) continue;
            else sb.append(s.charAt(i));
        }

        return sb.toString();
    }
}