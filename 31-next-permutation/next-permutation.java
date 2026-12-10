class Solution {
    public void nextPermutation(int[] nums) {
        int index = -1;
        int n = nums.length;
        for (int i = n - 2; i >= 0; i--) {
            if (nums[i] < nums[i + 1]) {
                index = i;
                break;
            }
        }
        if (index != -1) {
            for (int i = n - 1; i >= index; i--) {
                if (nums[i] > nums[index]) {
                    swap(nums, i,index);
                    break;
                }
            }
            reverse(nums, index + 1, n - 1);
        } else

        {

            reverse(nums, 0, n - 1);
        }

    }

    public void swap(int arr[],int a, int b) {
        int temp = arr[a];
        arr[a] = arr[b];
        arr[b] = temp;
    }

    public void reverse(int arr[], int i, int j) {
        while (i < j) {
            swap(arr, i,j);
            i++;
            j--;
        }
    }

}