//this is basically the inbuilt function of arrays to sort an array.

import java.util.Arrays;
public class InbuiltSort {
    public static void main(String[] args) {
        int arr[]={5,4,1,3,2};
        Arrays.sort(arr);
        for(int num:arr){
            System.out.print(num+" ");
        }
    }
}

// sorting based on index 

// import java.util.Arrays;
// public class InbuiltSort {
//     public static void main(String[] args) {
//         int arr[]={5,4,1,3,2};
//         Arrays.sort(arr,0,3);
//         for(int num:arr){
//             System.out.print(num+" ");
//         }
//     }
// }


