class Solution {
    public String[] getFolderNames(String[] names) {
        HashMap<String, Integer> map = new HashMap<>();
        
        String[] result = new String[names.length];
        
        for(int i = 0; i < names.length; i++){
            String name = names[i];
            if(!map.containsKey(name)){
                result[i] = name;
                map.put(name, 1);
            }
            else{
                int val = map.get(name);
                StringBuilder sb = new StringBuilder(name);
                sb.append("(");
                sb.append(val);
                sb.append(")");   // gta(2)
                
                while(map.containsKey(sb.toString())){
                    val++;
                    sb = new StringBuilder(name);
                    sb.append("(");
                    sb.append(val);
                    sb.append(")");
                }
                map.put(sb.toString(), 1);
                map.put(name, val + 1);
                result[i] = sb.toString();
            }
        }
        return result;
        
    }
}