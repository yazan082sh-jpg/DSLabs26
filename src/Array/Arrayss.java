//Array
package Array;

import java.util.Scanner;

public class Arrayss {
   public void traverSal(int []a){
       for (int i=0 ;i<a.length ; i++)
           System.out.println("index["+i+"]="+a[i]);
       System.out.println("================");
   }


   public void update(int []a, int index , int nvalue) {
       if (index < 0 || index >= a.length)
           System.out.println("index not found");
       else {
           a[index]=nvalue;
   }}


       public void delete(int []a, int index ) {
           if (index < 0 || index >= a.length)
               System.out.println("index not found");
           else
               a[index] = 0;}


    public void shift_left_delete(int []a , int index){
        if (index < 0 || index >= a.length){
            System.out.println("index not found");
        return;}
        for (int i=index ; i<a.length-1 ; i++){
            a[i] =a[i+1];
        }
        a[a.length-1]=Integer.MIN_VALUE;
    }

    public int LinearSearch(int []a , int svalue){
        for (int i=0 ;i<a.length ; i++){
            if(svalue==a[i])
                return i;
        }
        return -1;
    }

    public int BinarySearch(int []a , int svalue , int fIndex , int lIndex){
       while (fIndex <= lIndex){
           int mid = (fIndex + lIndex)/2;
           if (svalue == a[mid])
               return mid;
           if (svalue > a[mid])
               fIndex = mid + 1;
           if(svalue < a[mid])
               lIndex = mid - 1; }
        return -1;
    }






}









//    public void revers_traverSal(int []a) {
//        for (int i = a.length - 1; i >= 0; i--)
//            System.out.println("index[" + i + "]=" + a[i]);
//        System.out.println("================");
//    }

//    public void input(int []a){
//        System.out.println("Enter"+a.length+"element:");
//        for(int i=0; i< a.length ;i++)
//            a[i]=Scanner


//        System.out.println("Enter "+a.length+"element:");
//        for(int i=0; i<a.length ;i++)
//            a[i]= Scanner.nextInt();}


