package ArraysPractice;

import java.util.Scanner;
import java.util.Arrays;

public class SetMisMatch {

    public static void main(String[] args) {

        int[] arr={2,2};

        int[] Mismatch=SetMismatch(arr);

        System.out.println("Duplicate : "+Mismatch[0]+" "+"Missing : "+Mismatch[1]);


    }

    static int[] SetMismatch(int[] arr){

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
