class Solution {
    public boolean isPalindrome(int x) {

        char[] digits = String.valueOf(x).toCharArray();

        int left = 0;
        int right =digits.length-1;

        while(left < right){
            if(digits[left] != digits[right]){

                return false;
                
                
            }
            left++;
            right--;
        }

        return true;
        
    }
}