class Solution {
    public List<String> generatePossibleNextMoves(String currentState){
        List<String> result = new ArrayList<>();
        if(currentState == null || currentState.length() < 2) {
            return result;
        }
        StringBuilder sb = new StringBuilder(currentState);
        

        for (int i = 0; i < sb.length() - 1; i++) {
            char firstChar = sb.charAt(i);
            char secondChar = sb.charAt(i+1);
            if(firstChar == '+' && secondChar == '+') {
                sb.setCharAt(i, '-');
                sb.setCharAt(i+1, '-');
                result.add(sb.toString());

                sb.setCharAt(i, '+');
                sb.setCharAt(i+1, '+');
                
            }
            
        }
        return result;
        }
}
