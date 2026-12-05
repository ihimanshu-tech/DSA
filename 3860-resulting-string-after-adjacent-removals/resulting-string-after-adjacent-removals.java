
class Solution {
    public String resultingString(String s) {
        int n = s.length();

        StringBuilder sb = new StringBuilder();
        Stack<Character> st = new Stack<>();

        for (int i = 0; i < n; i++) {

            char curr = s.charAt(i);

            if (!st.empty() &&
                (st.peek() == curr - 1 ||
                 st.peek() == curr + 1 ||
                 (st.peek() == 'a' && curr == 'z') ||
                 (st.peek() == 'z' && curr == 'a'))) {

                st.pop();
            } 
            else {
                st.push(curr);
            }
        }

        while (!st.empty()) {
            sb.append(st.pop());
        }

        return sb.reverse().toString();
    }
}
