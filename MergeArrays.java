package ArraysPractice;

import java.util.Scanner;
import java.util.Arrays;

public class MergeArrays {

    public static void main(String[] args) {

        int[] arr1={12,21,23,29,35};
        int[] arr2={14,26,37,20,10};

        int[] Merged=MergeArray(arr1,arr2);

        for(int i=0;i<Merged.length;i++){

            System.out.print(Merged[i]+ " ");
        }



    }

    static int[] MergeArray(int[] arr1,int[] arr2){

        int length1=arr1.length;
        int length2=arr2.length;

        int[] result=new int[length1+length2];

        for(int i=0;i<arr1.length;i++){

            result[i]=arr1[i];
        }

        for(int i=0;i<arr2.length;i++){

            result[length1+i]=arr2[i];
        }

        return result;


    }



}
