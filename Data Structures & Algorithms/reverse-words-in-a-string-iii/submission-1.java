class Solution {
    public String reverseWords(String s) {
        String[] arr = s.split(" ");
        int n = arr.length;
        int i = 0;
        for(String a : arr){
            arr[i++] = reverse(a);
        }
        StringBuilder res = new StringBuilder();
        for(String a : arr) {
            res.append(a + " ");
        }

        return res.toString().trim();


        
    }

    public String reverse(String s) {
        StringBuilder sb = new StringBuilder(s);
        return sb.reverse().toString();
    }
}
