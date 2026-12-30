class Solution {
    public String resultingString(String s) {
        Stack<Character> st = new Stack<>();
        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < s.length(); i++) {
            char curr = s.charAt(i);
            if (!st.isEmpty()) {
                int diff = Math.abs(st.peek() - curr);
                // Check both regular adjacent (diff == 1) and circular 'z'-'a' (diff == 25)
                if (diff == 1 || diff == 25) {
                    st.pop();
                    continue;
                }
            }
            st.push(curr);
        }

        while (!st.isEmpty()) {
            sb.append(st.pop());
        }

        return sb.reverse().toString();
    }
}
