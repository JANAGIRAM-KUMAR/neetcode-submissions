class Solution {
    public String reverseWords(String s) {
        String[] arr = s.split(" ");
        int n = arr.length;
        String[] resArr = new String[n];
        int i = 0;
        for(String a : arr){
            resArr[i++] = reverse(a);
        }
        StringBuilder res = new StringBuilder("");
        for(String a : resArr) {
            res.append(a + " ");
        }

        return res.toString().trim();


        
    }

    public String reverse(String s) {
        StringBuilder sb = new StringBuilder(s);
        return sb.reverse().toString();
    }
}
