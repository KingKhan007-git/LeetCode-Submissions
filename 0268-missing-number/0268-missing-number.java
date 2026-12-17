class Solution {
    public int missingNumber(int[] nums) {

        int i = 0;

        while(i < nums.length){

            int correctIndex = nums[i];


            // CORRECT INDEX MAE HAI KI CHECK KARNE 
            if(nums[i] < nums.length && nums[i] != nums[correctIndex]){
                int temp = nums[i];
                nums[i] = nums[correctIndex];
                nums[correctIndex] = temp;
            }
            else{
                i++;
            }
        }
        // MISSING NUMBER DHUNNE
        for(int j = 0; j < nums.length; j++){
            if(nums[j] != j){
                return j;
            }
        }

        return nums.length;
        
    }
}