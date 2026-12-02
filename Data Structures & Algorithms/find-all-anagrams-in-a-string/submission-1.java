class Solution {
    public List<Integer> findAnagrams(String s, String p) {
        List<Integer> res = new ArrayList<Integer>();
        int n = s.length();
        int m = p.length();
        
        
        char[] pArr = p.toCharArray();
        Arrays.sort(pArr);
        String pString = new String(pArr);

        for(int i = 0; i <= n - m; i++) {
            char[] subArray = s.substring(i, i+m).toCharArray();
            Arrays.sort(subArray);
            if(new String(subArray).equals(pString)) {
                res.add(i);
            }
        }
        return res;

    }
}
