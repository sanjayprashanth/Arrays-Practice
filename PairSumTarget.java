package ArraysPractice;

import java.util.Scanner;
import java.util.Arrays;

public class PairSumTarget {

    public static void main(String[] args) {

        int[] arr={12,23,34,20,32,21,};

        int target=32;

        PairSum(arr,target);




    }

    static void PairSum(int[] arr,int target){

        for(int i=0;i<arr.length;i++){
            for(int j=i+1;j<arr.length;j++){

                if(arr[i]+arr[j]==target){
                    System.out.println("Pair found : ("+arr[i]+" "+arr[j]+")");
                }
            }
        }
    }
}
