import java.util.ArrayDeque;
import java.util.Deque;

class Solution {
    public String resultingString(String s) {
        StringBuilder str = new StringBuilder();
        Deque<Character> dq = new ArrayDeque<>();
        
        for (char ch : s.toCharArray()) {
            if (!dq.isEmpty() && (Math.abs(dq.peek() - ch) == 1 || Math.abs(dq.peek() - ch) == 25)) {
                dq.pop();
            } else {
                dq.push(ch);
            }
        }
        
        while (!dq.isEmpty()) {
            str.append(dq.removeLast());
        }
        
        return str.toString();
    }
}
