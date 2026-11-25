package sorting;

public class MergeSort {
    public static void main(String[] args) {
        int [] arr = {2,1,5,3,4};
        sort(arr, 0, arr.length -1);
        for(int i : arr){
            System.out.print(arr[i] + " ");
        }
    }

    public static  void sort(int [] arr, int l, int r){

        int mid = (l + r )/2;
        if(l < r){
            sort(arr, l, mid);
            sort(arr, mid + 1, r);
            merge(arr, l, mid, r);
        }
        
    }

    private static void merge(int[] arr, int l, int mid, int r) {
        int leftArr = mid - l + 1;
        int rightArr = r - mid ;

        int [] larr = new int[leftArr];
        int [] rarr = new int[rightArr];

        for(int  k = 0 ; k < leftArr ; k++){
            larr[k] = arr[l + k];
        }

        for(int  k = 0 ; k < rightArr ; k++){
            arr[k] = arr[mid + 1 +k];
        }

        int i =0, j =0;
        while(i < leftArr &&  j < rightArr){
            if(larr[i] < rarr[j]){
                arr[l] = larr[i];
                i++;
            }else if(larr[i] > rarr[j]){
                arr[l] = rarr[j];
                j++;
            }
            l++;
        }

        while(i < leftArr){
            arr[l] = larr[i];
            i ++;
            l ++;
        }
        while(j < rightArr){
            arr[l] = rarr[j];
            j ++;
            l++;
        }
    }
}
