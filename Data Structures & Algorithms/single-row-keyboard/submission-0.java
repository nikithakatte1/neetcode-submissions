class Solution {
    public int calculateTime(String keyboard, String word) {
        Map<Character, Integer> map = new HashMap<>();
        for (int i = 0; i < keyboard.length(); i++) {
            map.put(keyboard.charAt(i), i);
        }

        int result = 0;
        int prevIndex = 0;

        for (int i = 0; i < word.length(); i++) {
            int currIndex = map.get(word.charAt(i));
            result += Math.abs(currIndex - prevIndex);
            prevIndex = currIndex;
        }

        return result;
    }
}