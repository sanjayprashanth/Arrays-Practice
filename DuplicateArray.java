package ArraysPractice;

import java.util.Scanner;
import java.util.Arrays;

public class DuplicateArray {

    public static void main(String[] args) {

        int[] arr={12,34,41,28,67,59,34,12,75,82};

        Duplicate(arr);




    }

    static void Duplicate(int[] arr){

        for(int i=0;i<arr.length-1;i++){

            Arrays.sort(arr);

            if(arr[i]==arr[i+1]){
                System.out.println("Duplicate array : "+arr[i]);
            }



        }

    }
}
