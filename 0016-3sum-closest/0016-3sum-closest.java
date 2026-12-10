class Solution {
    public int threeSumClosest(int[] nums, int target) {

        Arrays.sort(nums);

        int closest = nums[0] + nums[1] + nums[2];

        for(int i = 0; i < nums.length-2; i++){
            if(i > 0 && nums[i] == nums[i -1]){
                continue;
            }

            int first = i + 1;
            int last = nums.length-1;

            while(first<last){
                int sum = nums[i] + nums[first] + nums[last];

                int currentDifference = Math.abs(sum - target);

                if(currentDifference < Math.abs(closest - target)){
                    closest = sum;
                }

                if(sum < target){
                    first++;
                }
                else if(sum > target){
                    last--;
                }
                else{
                    return sum;
                }
            }
        }

        return closest;
        
    }
}