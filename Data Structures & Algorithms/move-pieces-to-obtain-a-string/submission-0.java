class Solution {
    public boolean canChange(String s, String t) {

        if(s.length() != t.length()) return false;

        StringBuilder st = new StringBuilder();
        StringBuilder tg = new StringBuilder();

        for(int i = 0; i < s.length(); i++){
            if(s.charAt(i) != '_') st.append(s.charAt(i));
            if(t.charAt(i) != '_') tg.append(t.charAt(i));
        }

        if(!st.toString().equals(tg.toString())) return false;



        int sL = 0, sR = 0;
        int tL = 0, tR = 0;
        for(int i = 0; i < s.length(); i++){
            if(s.charAt(i) == 'L') sL++;
            else if (s.charAt(i) == 'R') sR++;

            if(t.charAt(i) == 'L') tL++;
            else if (t.charAt(i) == 'R') tR++;

            
            if(tL < sL) return false;
            if(tR > sR) return false;
            
        }

        return true;

    }
}
