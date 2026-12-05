class Solution {
    public String resultingString(String s) {
        int n = s.length();
        char[] stack = new char[n];
        int top = 0;

        for (int i = 0; i < n; i++) {
            char ch = s.charAt(i);

            if (top > 0) {
                char prev = stack[top - 1];
                boolean isAdjacent =
                        (prev - ch == 1) ||
                        (ch - prev == 1) ||
                        (prev == 'a' && ch == 'z') ||
                        (prev == 'z' && ch == 'a');

                if (isAdjacent) {
                    top--;
                    continue;
                }
            }

            stack[top++] = ch;
        }

        int count = 0;
        for (int j = 0; j < top; j++) {
            if (stack[j] != ' ') {
                count++;
            }
        }

        char[] result = new char[count];
        int idx = 0;
        for (int j = 0; j < top; j++) {
            if (stack[j] != ' ') {
                result[idx++] = stack[j];
            }
        }

        return new String(result);
    }
}