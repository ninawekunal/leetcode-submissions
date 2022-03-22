class Solution {
    public int calculate(String s) {
        if(s.length() == 0 || s == ""){
            return 0;
        }
        
        Stack<Integer> stack = new Stack<>();
        char operator = '+';
        int current_num = 0;
        int num;
        for(int i = 0; i < s.length(); i++){
            char c = s.charAt(i);
            
            if(Character.isDigit(c)){
                current_num = current_num * 10 + (c - '0');
            }
            
            if((c != ' ' && !Character.isDigit(c)) || i == s.length() - 1){
                switch(operator){
                    case '+': 
                        stack.push(current_num);
                        break;
                    case '-':
                        stack.push(-current_num);
                        break;
                    case '*':
                        num = stack.pop();
                        stack.push(current_num * num);
                        break;
                    case '/':
                        num = stack.pop();
                        stack.push((int)num / current_num);
                        break;
                }
                current_num = 0;
                operator = s.charAt(i);
            }
        }
        
        int result = 0;
        while(!stack.isEmpty()){
            result += stack.pop();
        }
        return result;
    }
}