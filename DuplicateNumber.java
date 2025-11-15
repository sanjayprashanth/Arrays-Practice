package ArraysPractice;

import java.util.Scanner;
import java.util.Arrays;

public class DuplicateNumber {

    public static void main(String[] args) {

        int[] arr={1,3,4,2,2};

        int Duplicate=DuplicateNo(arr);

        System.out.println(Duplicate);


    }

    static int DuplicateNo(int[] arr){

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

        for(int index=0;index<arr.length;index++){

            if(arr[index]!=index+1){

                return arr[index];
            }
        }
        return -1;
    }
}
