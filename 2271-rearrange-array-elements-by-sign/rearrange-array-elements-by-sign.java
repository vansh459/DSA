class Solution {
    public int[] rearrangeArray(int[] nums) {
        int n = nums.length;
        int[] pos = new int[n/2];
        int[] neg = new int[n/2];
        int p=0;
        int x=0;
        for(int i=0;i<n;i++){
            if(nums[i]>0){
                pos[p]= nums[i];
                p++;
            }
             if(nums[i]<0){
                neg[x]= nums[i];
                x++;
            }

        }
        int po=0;
        int ne =0;

        for(int i=0;i<n;i++){
            if(i%2==0){
                nums[i]=pos[po];
                po++;
            }
            else{
                nums[i]=neg[ne];
                ne++;
            }

        }
        return nums;
    }
}