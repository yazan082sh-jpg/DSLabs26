package Array;

import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        Arrayss arr= new Arrayss();
        int []numbers={1,2,3,4,5};
        arr.update(numbers , 1, 5);
        //arr.delete(numbers,2);
        arr.shift_left_delete(numbers , 3);
        arr.traverSal(numbers);
       // arr.LinearSearch(numbers , 5);
        //int result = arr.LinearSearch(numbers , 5);
       // int result = arr.LinearSearch(numbers , 33);
        //int result = arr.BinarySearch(numbers , 74 , 0, numbers.length -1);
//        if(result!=-1)
//            System.out.println("value found at index:"+result);
//        else
//            System.out.println("value not found");












        //int [] numbers={1,2,3,4,5};
        //int [] numbers2=new int[5];
        //int []numbers= new int[10];
        //arr.input(numbers);
        //arr.input(numbers);
        //arr.traverSal(numbers);



        //System.out.println(Arrays.toString(numbers));
        //for(int i=4; i>=0 ;i--)
          //  System.out.println(numbers[i]);

       // for(int i=4; i>=0 ;i--)
           // System.out.println("index["+i+"]="+numbers[i]);


    }

}
