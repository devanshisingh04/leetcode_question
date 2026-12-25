class Solution {
    public int searchInsert(int[] nums, int target) {
       int n = nums.length;
       int low =0 ;
       int high = n -1;
       while(low<=high){
        int mid = (low+high)/2;
        if(nums[mid]==target){
            return mid;
        }
        if(nums[mid] < target){
            low = mid+1;
        }
        else{
            high = mid-1;
        }
       
        }
    //    for(int i =0; i<n-1;i++){
    //         if(nums[i]<target)
    //          return i+1;
      // } 
       return low;
    }
}