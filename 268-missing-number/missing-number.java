class Solution {
    public int missingNumber(int[] nums) {
        int n = nums.length;
        boolean[] arr = new boolean[n+1];
        
        for(int i=0;i<n;i++){
            arr[nums[i]]=true;
        }
        for(int j=0;j<=n;j++){
            if(arr[j]==false){
                return j;
            }

        }
        return 0;
        
        
    
        
    }
}