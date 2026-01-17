import java.util.Arrays;
import java.util.Scanner;

public class Input {
   public static void main(String[] args) {

       // array of primitives
       Scanner in= new Scanner(System.in);
        int[] arr= new int[5];
        arr[0]=23;
        arr[1]=45;
        arr[3]=278;
        arr[4]=455;
        arr[2]=234;


        System.out.println(arr[3]);

        for(int num:arr){
            System.out.println(num+" ");
        }

        // input using for loops

//       for (int i = 0; i <arr.length ; i++) {
//           arr[i]=in.nextInt();
//       }
//
//       for (int i = 0; i <arr.length ; i++) {
//           arr[i]=in.nextInt();
////           System.out.print(arr[i]+" ");
//       }
//       for(int num:arr){
//           System.out.print(num+" ");
//       }


       // arrray of objects

//       System.out.println(Arrays.toString(arr));  // using this method

       String[] str= new String[4];
       for (int i = 0; i < str.length; i++) {
           str[i]=in.next();
       }
       System.out.println(Arrays.toString(str));

       // modifying the array,
       str[1]="Aakrit";
       System.out.println(Arrays.toString(str));

    }
}
