package ArraysPractice;

import java.util.Scanner;
import java.util.Arrays;

public class CountEvenAndOdd {

    public static void main(String[] args) {

        Scanner obj = new Scanner(System.in);

        System.out.println("Enter the Size ");

        int size = obj.nextInt();

        int[] arr = new int[size];

        System.out.println("Enter the Numbers ");

        for (int i = 0; i < arr.length; i++) {

            arr[i] = obj.nextInt();

        }

        int even=CountEven(arr);
        System.out.println("No of Even Numbers in the Array : "+even);

        int odd=CountOdd(arr);
        System.out.println("No of Odd Numbers in the Array : "+odd);



    }

    static int CountEven(int[] arr){

        int count=0;

        for(int i=0;i<arr.length;i++){

            if(arr[i]%2==0){
                count++;
            }
        }
        return count;
    }

    static int CountOdd(int[] arr){

        int count=0;

        for(int i=0;i<arr.length;i++){

            if(arr[i]%2!=0){
                count++;
            }
        }
        return count;
    }







}
