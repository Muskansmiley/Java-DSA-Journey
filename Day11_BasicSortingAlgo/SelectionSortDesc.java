// sorting the array in Descending order using Selection Sort.

public class SelectionSortDesc {
    public static void selectionSortReverse(int[]arr){
        for(int i=0;i<arr.length-1;i++){
            int maxPos=i;
            for(int j=i+1;j<arr.length;j++){
                if(arr[j]>arr[maxPos]){
                    maxPos=j;
                }
            }
            int temp=arr[maxPos];
            arr[maxPos]=arr[i];
            arr[i]=temp;
        }
    }
    public static void main(String[] args) {
        int arr[]={3, 6, 2, 1, 8, 7, 4, 5, 3, 1};
        selectionSortReverse(arr);
        for(int num:arr){
            System.out.print(num+" ");
        }
    }
}
