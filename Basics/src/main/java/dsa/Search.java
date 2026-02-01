package dsa;

public class Search {
    public static void main(String[] args) {
        int nums[] = {5,7,9,11,12,13};
        int target =11;
        int res=linearSearch(nums,target);
        int result = binarySearch(nums,target);

        int index = binarySearchRecursive(nums,target,0,nums.length-1);
        System.out.println("Binary search recursive: " +index);
        System.out.println("Binary Search: "+result);
        if(res!=-1)
            System.out.println("Element found at index: "+res);
        else
            System.out.println("Element not found");
    }

    private static int binarySearchRecursive(int[] nums, int target, int start, int end) {
        if(start<=end) {
            int mid = (start + end) / 2;
            if (nums[mid] == target) {
                return mid;
            } else if (nums[mid] < target) {
               return binarySearchRecursive(nums, target, mid + 1, end);
            } else if (nums[mid] > target) {
                return binarySearchRecursive(nums, target, start, mid-1);
            }
        }
        return -1;
    }

    private static int binarySearch(int[] nums, int target) {
        int left =0;
        int right = nums.length-1;
        while(left<=right) {
            int mid = (left+right)/2;
            if(nums[mid]==target)
                return mid;
            else if (nums[mid] < target) {
                left = mid+1;
            }
            else {
                right = mid-1;
            }
        }
        return -1;
    }

    private static int linearSearch(int[] nums, int target) {
       for(int i=0;i<nums.length;i++){
           if(nums[i] == target) {
               return i;
           }
       }
       return -1;
    }
     // Recursive function for binary search

}
