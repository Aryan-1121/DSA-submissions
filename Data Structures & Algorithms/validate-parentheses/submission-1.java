class Solution {
    public boolean isValid(String s) {

        Deque<Character> stack = new ArrayDeque<>();

        for (char ch : s.toCharArray()){

            char expected = switch(ch) {
                case ')' -> '(';
                case ']' -> '[';
                case '}' -> '{';
                default -> '\0';
            };

            if(ch == '(' || ch == '[' || ch == '{'){
                stack.push(ch);
            } else {
                if (!stack.isEmpty() && stack.peek().equals(expected)){
                    stack.pop();
                } else {
                    return false;
                }
            }
        }

        return stack.size() == 0 ? true : false;
    }
}
