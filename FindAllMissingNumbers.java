package ArraysPractice;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.Arrays;

public class FindAllMissingNumbers {

    public static void main(String[] args) {

        int[] arr={4,3,2,7,8,2,3,1};

        List<Integer> MissingNo=MissingNumbers(arr);

        System.out.println(MissingNo);




    }

    static List<Integer> MissingNumbers(int[] arr) {


        int i = 0;

        while (i < arr.length) {

            int correct = arr[i] - 1;

            if (arr[i] != arr[correct]) {

                int temp = arr[i];
                arr[i] = arr[correct];
                arr[correct] = temp;
            } else {
                i++;
            }

        }

        List<Integer> Missing=new ArrayList<>();

        for (int index = 0; index < arr.length; index++) {

            if(arr[index]!=index+1){

                Missing.add(index+1);

            }

        }

        return Missing;

    }
}
