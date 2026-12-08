class Solution {
    public void s(int nums[],int left,int right)
    {
        while(left<right)
        {
            int temp=nums[left];
            nums[left]=nums[right];
            nums[right]=temp;
            left++;
            right--;
        }
    }
    public void rotate(int[] nums, int k) {
        int n = nums.length;
        if (n == 0) return;

        k= k % n;
        s(nums,0,n-1);
        s(nums,0,k-1);
        s(nums,k,n-1);
        
    }
}
