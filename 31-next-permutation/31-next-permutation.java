class Solution {
    public void nextPermutation(int[] nums) {
        /*
        Approach:
        1. We loop from the end to the point where the value of the element is just smaller than the previous digit.
        2. Then We loop from the end to that point and find the element which is just greater than the element.
        3. We swap the two elements.
        4. Finally we reverse the sequence from end to the index of the point + 1;
        */
        
        int lastIndex = nums.length - 2; // For Comparing The Element With the Next Element
        int swapIndex = nums.length - 1; // For Swapping Value With The Element Just Greater.
        
        // Finding The Index Of The First Smaller Element Than Previous
        while(lastIndex >= 0 && nums[lastIndex] >= nums[lastIndex + 1]){
            lastIndex--;
        }
        
        // Swapping The Number With The Previous Just Greater Value
        if(lastIndex >= 0){
            
            while(nums[swapIndex] <= nums[lastIndex]){
                swapIndex--;
            }
            
            swap(nums, lastIndex, swapIndex);
            
        }
        
        // Reversing All Elements Behind The Number
        // In The Edge Case Of The Number Being In Descending Order, The Whole Number Will Be Reversed
        reverse(nums, lastIndex+1);
        
    }
    
    //Swap Function
    public void swap(int[] nums, int i, int j){
        
        int temp = nums[i];
        nums[i] = nums[j];
        nums[j] = temp;
        
    }
    
    // Reverse Function
    public void reverse(int[] nums, int i){
        
        int j = nums.length - 1;
        
        while(i<j){
            swap(nums, i, j);
            i++;
            j--;
        }
        
    }
}
    

// class Solution {
//     public void swap(int[] a,int p1,int p2){
//         int temp = a[p1];
//         a[p1]=a[p2];
//         a[p2]=temp;
//     }
//     public void reverse(int[] a,int idx){
//         int p1 = idx;
//         int p2 = a.length-1;
        
//         while(p1<p2){
//             swap(a,p1,p2);
//             p1++;p2--;
//         }
        
//     }
//     public void nextPermutation(int[] a) {
//         // step 1 -> linear traversal from from back
//         // step 2 => find the first element that is smaller than i+1 a[i]<a[i+1](front traversal)
//         // step 3 => again find a element greater than a[i] and swap then reverse from a[i+1] -> end
//         int p1=0;
//         int p2=0;
//         for(int i=a.length-2;i>=0;i--){
//             if(a[i]<a[i+1]) {
//                 p1=i;
//                 break;
//             }else{
//                 reverse(a,0);
//                 return;
//             }
//         }
//         for(int i=a.length-1;i>=0;i--){
//             if(a[i]>a[p1]){
//                 p2=i;
//             }
//         }
//         swap(a,p1,p2);
//         reverse(a,p1+1);
        
//     }
// }