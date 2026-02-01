package dsa;

public class Bubblesort {
    public static void main(String[] args) {
        int nums[] = {6,5,4,3,2,1,0};
        System.out.println("Before sorting");
        for(int num:nums) {
            System.out.print(num+" ");
        }
        for(int i=0;i<nums.length;i++){
            for(int j=0;j<nums.length-i-1;j++){
                if(nums[j]>nums[j+1]) {
                    int temp=nums[j];
                    nums[j]=nums[j+1];
                    nums[j+1]=temp;
                }
            }
        }
        System.out.println();
        System.out.println("After sorting");
        for(int num:nums) {
            System.out.print(num+" ");
        }
        //Time complexity -O(n^2)
    }
}
