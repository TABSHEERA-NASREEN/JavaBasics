package dsa;

public class MergeSort {
    private static void mergeSort(int[] arr, int l, int r) {
        if(l<r) {
            int mid =(l+r)/2;
            mergeSort(arr,l,mid);
            mergeSort(arr,mid+1,r);
            merge(arr,l,mid,r);
        }
    }
    private static void merge(int[] arr, int l, int mid, int r) {
        int l1=mid-l+1;
        int l2=r-mid;
        int larr[] = new int[l1];
        int rarr[] = new int[l2];
        for(int i=0;i<l1;i++){
            larr[i]=arr[l+i];
        }
        for(int i=0;i<l2;i++){
            rarr[i]=arr[mid+1+i];
        }
        int i=0,j=0,k=l;
        while(i<l1 && j<l2) {
            if(larr[i]<=rarr[j]){
                arr[k]=larr[i];
                i++;
            }
            else {
                arr[k]=rarr[j];
                j++;
            }
            k++;
        }
        while(i<l1){
            arr[k]=larr[i];
            i++;
            k++;
        }
        while(j<l2){
            arr[k]=rarr[j];
            j++;
            k++;
        }

    }


    public static void main(String[] args) {
        int[] arr = {5,6,1,3,4,9,2};
        System.out.println("Before sorting");
        for(int num:arr) {
            System.out.print(num+" ");
        }
        mergeSort(arr,0,arr.length-1);

        System.out.println("After sorting");
        for(int num:arr) {
            System.out.print(num+" ");
        }
    }
}
