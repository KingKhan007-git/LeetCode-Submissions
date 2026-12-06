class Solution {
    public int[] replaceElements(int[] arr) {
        int ans[] = new int[arr.length];

        for(int i = 0; i<arr.length; i++){
            int maxValue = -1;
            for(int j = i+1; j<arr.length; j++){
                if(arr[j]>maxValue){
                    maxValue = arr[j];
                }

            }
            ans[i] = maxValue;
        }
        return ans;
        
    }
}