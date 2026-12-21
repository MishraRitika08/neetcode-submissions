class Solution {
    //function to give sum of squares of digits of n
    private int digitSum(int n){
        int num = n;
        int sum = 0;
        while(num>0){
            int dig = num%10;
            num /= 10;
            sum+=(dig * dig);
        }
        return sum;
    }  
public boolean isHappy(int n) {
    HashSet<Integer> set = new HashSet<>();

    while(set.add(n)){
        if(n == 1) return true;
        int curr = digitSum(n);
        //if(!set.add(curr)) return false;
        n = curr;
    }
    return false;
}
}