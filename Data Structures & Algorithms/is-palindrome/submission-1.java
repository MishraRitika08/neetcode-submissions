class Solution {
    public boolean isPalindrome(String s) {
       
        String sn = (s.replaceAll("[^A-Za-z0-9]", "")).toUpperCase();
         int n = sn.length();

        for(int i=0;i<sn.length()/2;i++){
            if(sn.charAt(i) != sn.charAt(n-1-i)){
                return false;
            }
        }
        return true;
    }
}
