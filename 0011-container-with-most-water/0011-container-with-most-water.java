class Solution {
    public int maxArea(int[] height) {

        int first = 0;
        int last = height.length-1;

        int maxArea = 0;

        while(first<last){
            int width = last - first;
            int waterHeight = Math.min(height[first],height[last]);

            int currentArea = width * waterHeight;

            maxArea = Math.max(currentArea,maxArea);

            if(height[first]<height[last]){
                first++;
            }
            else{
                last--;
            }
        }
        return maxArea;
        
    }
}