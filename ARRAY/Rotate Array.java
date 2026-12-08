class Solution {
    public void reverse(int arr[],int left,int right)
    {
       while (left < right) {
                  int temp = arr[left];
                  arr[left] = arr[right];
                  arr[right] = temp;
                  left++;
                  right--;
                  
    }
    }
    public void rotateArr(int arr[], int d) {
        // code here
        int n = arr.length;
                if (n == 0) return;

        d = d % n;
        reverse(arr,d,arr.length-1);
        reverse(arr,0,d-1);
        reverse(arr,0,arr.length-1);
    }
}
