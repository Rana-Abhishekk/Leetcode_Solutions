class Solution {
     public  void swap(int[] a,int hi,int mid){
                int temp = a[mid];
                a[mid] = a[hi];
                a[hi] = temp;
    }
    public void sortColors(int[] nums) {
         int lo = 0;
        int mid = 0;
        int hi = nums.length-1 ;
        while(mid<=hi){
        switch(nums[mid]){
            case 0 : {
                swap(nums,lo,mid);
                mid++;
                lo++;
                break;
            }
            case 1: {
                mid++;
                break;
            }
            case 2 :{
                swap(nums,mid,hi);
                hi--;
                break;
            }
        }
        }
    }
}