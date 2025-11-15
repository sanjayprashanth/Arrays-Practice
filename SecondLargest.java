package ArraysPractice;

import java.util.Scanner;
import java.util.Arrays;

public class SecondLargest {

    public static void main(String[] args) {

        int[] arr={12,24,35,47,59,75,63,39,20,15};

        int Seclargest=SecLargest(arr);

        System.out.println(Seclargest);



    }

    static int SecLargest(int[] arr){

        int largest= Integer.MIN_VALUE;
        int secondlargest=Integer.MIN_VALUE;

        for(int i=0;i<arr.length;i++){

            if(arr[i]>largest){
                secondlargest=largest;
                largest=arr[i];
            }
            else if(arr[i]>secondlargest && arr[i]!=largest){
                secondlargest=arr[i];
            }


        }

        return secondlargest;



    }


}
