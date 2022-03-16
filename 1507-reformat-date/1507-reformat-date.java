class Solution {
    public String reformatDate(String date) {
        // 1. split on space -> 1st is date, 2nd is month, 3rd is year
        // 2. Create an array of date.
        // 3. For date: 
        //      a. Remove th from the date to get a number
//              b. Get date - 1th index from array.
        // 4. For months, create a map of months and its number.
        // 5. Look up in O(1) time.
              
        String[] days = new String[32];
        for(int i = 0; i < days.length; i++){
            if(i <= 9){
               days[i] = "0" + Integer.toString(i); 
            }
            else{
                days[i] = Integer.toString(i);
            }
        }
        
        HashMap<String, String> months = fillMonths();
        
        StringBuilder result = new StringBuilder();
        String[] dateString = date.split(" ");
        
        StringBuilder day = new StringBuilder();
        for(char c: dateString[0].toCharArray()){
            if(Character.isDigit(c)){
                day.append(c);
            }
            else{
                break;
            }
        }
        
        result.append(dateString[2]);
        result.append("-");
        result.append(months.get(dateString[1]));
        result.append("-");
        result.append(days[Integer.parseInt(day.toString())]);
        
        return result.toString();
    }
    
    public HashMap<String, String> fillMonths(){
        HashMap<String, String> months = new HashMap<>();
        months.put("Jan", "01");
        months.put("Feb", "02");
        months.put("Mar", "03");
        months.put("Apr", "04");
        months.put("May", "05");
        months.put("Jun", "06");
        months.put("Jul", "07");
        months.put("Aug", "08");
        months.put("Sep", "09");
        months.put("Oct", "10");
        months.put("Nov", "11");
        months.put("Dec", "12");
        return months;
    }
}