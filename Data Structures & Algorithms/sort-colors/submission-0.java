class Solution {
    public void sortColors(int[] nums) {
        
        int low = 0, mid =0, high = nums.length-1;

        while(mid<=high){
            // for the mid ==0
            if(nums[mid]==0){
                swap(nums,low,mid);
                low++;
                mid++;
            }
            // for the mid ==1
            else if(nums[mid]==1){
                mid++;
            }
            // for the mid ==2
            else{
                swap(nums,mid,high);
                high--;
            }
        }
    }
    private void swap(int[] nums, int i, int j){
        int temp = nums[i];
        nums[i] = nums[j];
        nums[j] = temp;

    }
}