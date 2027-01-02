import java.util.StringTokenizer;

class Solution {
    public String reverseWords(String s) {
        StringTokenizer st = new StringTokenizer(s, " ");
        StringBuilder sb = new StringBuilder();

        while (st.hasMoreTokens()) {
            String a = st.nextToken();
            sb.append(reverse(a)).append(" ");
        }

        sb.setLength(sb.length() - 1);
        return sb.toString();
    }

    public String reverse(String a) {
        int length = a.length();
        StringBuilder sb = new StringBuilder();
        for (int i = length-1; i >= 0; i--) {
            sb.append(a.charAt(i));
        }

        return sb.toString();
    }
}