package Sorting;

import java.util.*;
class Solution {
    public int[] selectionSort(int[] arr) {
        int n = arr.length;

        for (int boundary =0;boundary<n-1;boundary++){
            int minIndex = boundary;

            for ( int current = boundary +1 ; current < n ; current++ ){
                if (arr[current] < arr[minIndex] ) {
                    minIndex= current;

                }   
                     }
                if (minIndex != boundary ) {
                    int temp = arr[boundary];
                    arr[boundary] = arr[minIndex];
                    arr[minIndex] = temp;
                }     
        
                    }

        return arr;            
    }
}

public class Selection_Sort{
    public static void main(String[] args){
        int[] arr = {29,10,14,37,13};

        Solution obj = new Solution();

        int[] answer = obj.selectionSort(arr);
        System.out.println(Arrays.toString(answer));
    }
}