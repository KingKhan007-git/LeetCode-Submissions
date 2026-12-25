class Solution {
    public int findDuplicate(int[] nums) {

        //As we should'nt modify the array we use Floyds Cycle Algorithm

        int slow = 0;
        int fast = 0;

        do{
            slow = nums[slow]; // one step
            fast = nums[nums[fast]]; // two step movement
        }while(slow != fast);


        slow = 0; 

        while(slow != fast){
            slow = nums[slow];
            fast = nums[fast];
        }

        return slow;
        
    }
}