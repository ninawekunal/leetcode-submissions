class Solution {
    public String addStrings(String num1, String num2) {
        
        int carry = 0;
        
        StringBuilder result = new StringBuilder();
            
        int i = num1.length() - 1 , j = num2.length() - 1;
        while(i >=0  || j >=0){
            int sum = carry;
            if(i >= 0){
                int n1 = num1.charAt(i--) - '0';
                sum += n1;  // 1
            }
            if(j >= 0){
                int n2 = num2.charAt(j--) - '0';
                sum += n2;
            }
            result.insert(0, sum % 10);
            carry = sum / 10;
        }
        if(carry > 0){
            result.insert(0, carry);
        }
        return result.toString();
    }
}