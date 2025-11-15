package ArraysPractice;

import java.util.Scanner;
import java.util.Arrays;

public class SumAndAverage {

    public static void main(String[] args) {

        Scanner obj=new Scanner(System.in);

        System.out.println("Enter the Size of the Array : ");

        int size=obj.nextInt();

        int[] arr=new int[size];

        System.out.println("Enter the Numbers : ");

        for(int i=0;i<size;i++){

            arr[i]=obj.nextInt();
        }

        int sum=SumArray(arr);
        System.out.println("Sum of Array : "+sum);

        int average=AverageArray(arr,size);
        System.out.println("Average of Array : "+average);




    }

    static int SumArray(int[] arr){

        int sum=0;

        for(int i=0;i<arr.length;i++){

            sum=sum+arr[i];

        }
        return sum;
    }

    static int AverageArray(int[] arr,int size){

        int Average=0;

        for(int i=0;i<=arr.length;i++){

            Average=SumArray(arr)/size;
        }

        return Average;
    }


}
