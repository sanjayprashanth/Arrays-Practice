package ArraysPractice;

import java.util.Scanner;
import java.util.Arrays;

public class SortArray1toN {

    public static void main(String[] args) {

        int[] arr={3,1,5,4,2};

        SortArray(arr);

        for(int num : arr){

            System.out.print(num+ " ");
        }


    }

    static void SortArray(int[] arr){

        int i=0;

        while(i<arr.length){

            int correct=arr[i]-1;

            if(arr[i]!=arr[correct]){

                int temp=arr[i];
                arr[i]=arr[correct];
                arr[correct]=temp;
            }
            else{
                i++;
            }
        }
    }
}
