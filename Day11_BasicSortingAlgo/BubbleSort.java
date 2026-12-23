// by making function

public class BubbleSort{
    public static void bubblesort(int[]arr){
        for(int turn=0;turn<arr.length-1;turn++){
            for(int j=0;j<arr.length-1-turn;j++){
                if(arr[j]>arr[j+1]){
                    //swap
                    int temp=arr[j];
                    arr[j]=arr[j+1];
                    arr[j+1]=temp;
                }
            }
        }
    }
    public static void printArr(int arr[]){
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }
        System.out.println();

        // for(int num:arr){
        //     System.out.print(num+" ");
        // }
    
    }
    public static void main(String[] args) {
        int arr[]={5,4,1,3,2};
        bubblesort(arr);
        printArr(arr);
    }
}


// without making function 

// public class BubbleSort {
//     public static void main(String[]args){
//         int arr[]={5,1,4,3,2};
//         for(int i=0;i<arr.length-1;i++){
//             for(int j=0;j<arr.length-1-i;j++){
//                 if(arr[j]>arr[j+1]){
//                     int temp=arr[j];
//                     arr[j]=arr[j+1];
//                     arr[j+1]=temp;

//                 }
//             }
//         }
//         for(int num:arr){
//             System.out.print(num+" ");
//         }

//     }
// }
