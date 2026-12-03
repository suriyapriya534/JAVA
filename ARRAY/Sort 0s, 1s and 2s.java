class Solution {
    
    public void sortColors(int[] nums) {
        int mid=0;
        int low=0;
        int high=nums.length-1;
        while(high>=mid)
        {
            if(nums[mid]==0)
            {
                
                nums[mid]=nums[low];
                nums[low]=0;
                mid++;
                low++;               
            }
            else if(nums[mid]==1)
            {
                mid++;
            }
            else
            {
            
                nums[mid]=nums[high];
                nums[high]=2;
                high--;

            }
        }
        
    }
}
