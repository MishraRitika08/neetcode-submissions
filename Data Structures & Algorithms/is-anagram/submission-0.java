class Solution {
    public boolean isAnagram(String s, String t) {
        char[] sc = s.toCharArray();
        char[] tc = t.toCharArray();

        Arrays.sort(sc);
        Arrays.sort(tc);

        String sn = new String(sc);
        String tn = new String(tc);
        
        return sn.equals(tn);
    }
}
