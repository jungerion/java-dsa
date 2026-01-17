import java.util.Arrays;
import java.util.Scanner;

public class MultiDimension {
    static void main(String[] args) {


Scanner in = new Scanner(System.in);

//        int[][] arr= new int[3][];
//        int[][] arr2D={
//                {1,2,3},
//                {4,5,6},
//                {7,8,9,4,5,4,5}
//        };
//        System.out.println(Arrays.toString(arr2D[1]));
    int[][] arr=new int[3][3];
        System.out.println(arr.length);

// Input
        for (int row = 0; row < arr.length; row++) {
//            arr[i]=in.nextInt();
            // for each column in every row
            for (int col = 0; col < arr[row].length; col++) {
                arr[row][col]= in.nextInt();
            }
        }

        // Output

//        for (int row = 0; row < arr.length; row++) {
////            arr[i]=in.nextInt();
//            // for each column in every row
//            for (int col = 0; col < arr[row].length; col++) {
////                arr[row][col]= in.nextInt();
//                System.out.print(arr[row][col]+" ");
//            }
//            System.out.println();
//
//        }

//        for (int row = 0; row < arr.length; row++) {
////            arr[i]=in.nextInt();
//            System.out.println(Arrays.toString(arr[row]));
//
//        }

        for(int[] a: arr){
            System.out.println(Arrays.toString(a)   );
        }


    }
}
