package dsa;

public class SelectionSort   {
    public static void main(String[] args) {
        int nums[] = {6,5,4,3,2,1,0};
        int size = nums.length;
        System.out.println("Before sorting");
        for(int num:nums) {
            System.out.print(num+" ");
        }
        for(int i=0;i<size-1;i++){
            int minIndex=i;
            for(int j=i+1;j<size;j++){
                if(nums[minIndex]>nums[j]){
                    minIndex=j;
                }
            }
            int temp=nums[i];
            nums[i]=nums[minIndex];
            nums[minIndex]=temp;
        }
        System.out.println();
        System.out.println("After sorting");
        for(int num:nums) {
            System.out.print(num+" ");
        }
    }
}
