class Solution {
    public int[] plusOne(int[] digits) {
        int c=1;
        for(int i=digits.length-1;i>=0;i--){
            //if last digit is not 9
            if(digits[i]!=9){
                digits[i] = digits[i] + 1;
                return digits;
            }
            // else{
            //     digits[i] = 0;
            //     c=1;        
            // }
        }
        if(c==1){
            int[] ans = new int[digits.length+1];
            ans[0] = 1;
            return ans;
        }
        return digits;

    }
}
