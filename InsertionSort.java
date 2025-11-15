package ArraysPractice;

import java.util.Scanner;
import java.util.Arrays;

public class InsertionSort {

    public static void main(String[] args) {

        int[] arr={10,7,14,20,5,11};

        InsertSort(arr);

        for(int i=0;i<arr.length;i++){

            System.out.print(arr[i]+ " ");
        }







    }

    static void InsertSort(int[] arr){

        for(int i=0;i<arr.length-1;i++){

            for(int j=i+1;j>0;j--){

                if(arr[j]<arr[j-1]){

                    int temp=arr[j];
                    arr[j]=arr[j-1];
                    arr[j-1]=temp;
                }
                else{
                    break;
                }
            }
        }
    }
}
