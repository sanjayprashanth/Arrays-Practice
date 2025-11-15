package ArraysPractice;

import java.util.Scanner;
import java.util.Arrays;

public class LargestAndSmallest {

    public static void main(String[] args) {

        int[] arr={10,12,17,23,5,7,41,59,32,27};

        int ans1=Max(arr);
        System.out.println("Max Array : "+ans1);

        int ans2=Min(arr);
        System.out.println("Min Array : "+ans2);




    }

    static int Max(int[] arr){

        int Max=arr[0];

        for(int i=0;i<arr.length;i++){

            if(arr[i]>Max){
                Max=arr[i];
            }
        }
        return Max;


    }

    static int Min(int[] arr){

        int Min=arr[0];

        for(int i=0;i<arr.length;i++){

            if(arr[i]<Min){
                Min=arr[i];
            }
        }
        return Min;
    }

}
