class Solution {
    
    public boolean isCorrespondingClosing(char topStack, char currentClosing){
        // return whether top of the stack is corresponding with current closing
        if(topStack == '(' && currentClosing == ')'){
            return true;
        }
        else if(topStack == '[' && currentClosing == ']'){
            return true;
        }
        else if(topStack == '{' && currentClosing == '}'){
            return true;
        }
        return false;
    }
    
    public boolean isOpening(char c){
        if(c == '(' || c == '[' || c == '{'){
            return true;
        }
        return false;
    }
    
    
    public boolean isValid(String s) {
        if(s.length() % 2 != 0 || !isOpening(s.charAt(0))){
            return false;
        }
        Stack<Character> stack = new Stack<>();
        
        for(char c: s.toCharArray()){
            if(isOpening(c)){
                stack.push(c);
            }
            else if(!stack.isEmpty() && isCorrespondingClosing(stack.peek(), c)){
                stack.pop();
            }
            else if(!stack.isEmpty() && !isCorrespondingClosing(stack.peek(), c) || (stack.isEmpty() && !isOpening(c))){
                return false;
            }
        }
        return stack.isEmpty() ? true: false;
    }
}