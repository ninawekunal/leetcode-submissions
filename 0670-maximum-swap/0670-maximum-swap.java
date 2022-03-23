class Solution {
    public int maximumSwap(int num) {
        Map<Integer, Integer> map = new HashMap<>();
        
        char[] number = Integer.toString(num).toCharArray();
        
        for(int i = 0; i < number.length; i++){
            map.put(number[i] - '0', i);
        }
        
        for(int i = 0; i < number.length; i++){
            int current_num = number[i] - '0';
            for(int j = 9; j > current_num; j--){
                if(map.containsKey(j) && map.get(j) > i){
                    int index = map.get(j);
                    // can swap
                    char temp = number[index];
                    number[index] = number[i];
                    number[i] = temp;
                    return Integer.parseInt(String.valueOf(number));
                }
            }
        }
        return Integer.parseInt(String.valueOf(number));
    }
}