// sorting the array in Descending order using Insertion Sort.

public class InsertionSortDesc {
    public static void insertionSortReverse(int[]arr){
        for(int i=1;i<arr.length;i++){
            int curr=arr[i];
            int prev=i-1;
            
            //finding out the correct pos to insert
            while(prev>=0 && arr[prev]<curr){
                arr[prev+1]=arr[prev];
                prev--;
            }
            arr[prev+1]=curr;
        }
    }
    public static void main(String[] args) {
        int arr[]={3, 6, 2, 1, 8, 7, 4, 5, 3, 1};
        insertionSortReverse(arr);
        for(int num:arr){
            System.out.print(num+" ");
        }
    }
}
