class Solution {
    public String simplifyPath(String path) {
        String[] split = path.split("/");
        StringBuilder result = new StringBuilder();
        Stack<String> stack = new Stack();

        for (String str: split) {
            if (str.equals(".") || str.isEmpty()) continue;
            else if (str.equals("..")) {
                if (!stack.isEmpty()) stack.pop();
            } 
            else stack.push(str);
        }
        if (stack.isEmpty()) return "/";
        for (String str: stack) {
            result.append("/" + str);
        }
        return result.toString();
    }
}