package ArraysPractice;

import java.util.Scanner;
import java.util.Arrays;

public class ErrorNumbers {

    public static void main(String[] args) {

        int[] arr={5,3,6,1,3,2};

        int[] Error=ErrorNo(arr);

        System.out.println("Duplicate : "+Error[0]+" "+"Missing : "+Error[1]);



    }

    static int[] ErrorNo(int[] arr){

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

                return new int[]{arr[index],index+1};
            }
        }

        return new int[]{-1,-1};
    }
}
