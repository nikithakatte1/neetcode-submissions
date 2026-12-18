class Solution {
    public boolean confusingNumber(int n) {
        Map<Character, Character> invertedMap = new HashMap<>();
        invertedMap.put('0', '0');
        invertedMap.put('1', '1');
        invertedMap.put('6', '9');
        invertedMap.put('8', '8');
        invertedMap.put('9', '6');

        StringBuilder sb = new StringBuilder();

        char[] digits = String.valueOf(n).toCharArray();
        for(char ch : digits) {
            if(!invertedMap.containsKey(ch)) {
                return false;
            } 
            sb.append(invertedMap.get(ch));
        }
        
        sb.reverse();
        int num = Integer.parseInt(sb.toString());
        if (n != num) {
            return true;
        } else {
            return false;
        }
        
    }
}


