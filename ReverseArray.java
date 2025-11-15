package ArraysPractice;

import java.util.Scanner;
import java.util.Arrays;

public class ReverseArray {

    public static void main(String[] args) {

        int[] arr={34,87,45,12,95,65,29,38};

        Reverse(arr);

        for(int i=0;i<arr.length;i++){

            System.out.print(arr[i]+ " ");
        }





    }

    static void Reverse(int[] arr){

        int start=0;
        int end=arr.length-1;

        while(start<=end){

            int temp=arr[start];
            arr[start]=arr[end];
            arr[end]=temp;

            start++;
            end--;

        }

    }
}
