package ArraysPractice;

import java.util.Scanner;
import java.util.Arrays;

public class SelectionSort {

    public static void main(String[] args) {

        int[] arr={15,18,54,48,35,29};

        SelectSort(arr);

        System.out.println(Arrays.toString(arr));


    }

    static void SelectSort(int[] arr){

        for(int i=0;i<arr.length-1;i++){

            int Min=i;

            for(int j=i+1;j<arr.length;j++){

                if(arr[j]<arr[Min]){

                    Min=j;
                }

            }

            int temp=arr[i];
            arr[i]=arr[Min];
            arr[Min]=temp;

        }




    }
}