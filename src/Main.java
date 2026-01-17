import java.util.Arrays;

public class Main{
  public static void main(String[] args) {

      // Q: store a rol number

      int a =19;

      // Q: store a person's name
      String name="Aakrit Jung Shah";

//      // Q: store 5 roll numbers
//      //Array
//      //datatype[] variable_name= new datatype[size];
//      int[] rnos= new int[5];
//      // OR directly
//      int[] rnos2={1,23,45,67,89,99};

      int [] ros; // declaration of arrray, ros is getting defoned in the stack

      ros= new int[5]; // Here the object is created in the heap`

      System.out.println(ros[4]);

      String[] arr= new String[4];
      System.out.println(arr[1]);

    for(String ele: arr){
        System.out.println(ele);
    }


    }
}