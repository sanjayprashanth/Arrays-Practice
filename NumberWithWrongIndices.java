package ArraysPractice;

import java.util.Scanner;
import java.util.Arrays;

public class NumberWithWrongIndices {

    public static void main(String[] args) {

        int[] arr={3,1,2,4};

        int[] index=WrongIndex(arr);

        System.out.println(Arrays.toString(index));


    }

    static int[] WrongIndex(int[] arr){

        int count=0;

        for(int i=0;i<arr.length;i++){

            if(arr[i]!=i+1){
                count++;
            }
        }

        int[] wrong=new int[count];

        int j=0;

        for(int i=0;i<arr.length;i++){

            if(arr[i]!=i+1){

                wrong[j++]=arr[i];
            }
        }

        return wrong;


    }



}
