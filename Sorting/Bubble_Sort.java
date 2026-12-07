package Sorting;
import java.util.*;
 class Solution{
    public int[] bubbleSort (int[] arr){
        int n = arr.length;
        for (int pass =0;pass<n-1;pass++){
            for(int j=0;j<n-pass-1;j++){
                if (arr[j]>arr[j+1]){
                    int temp = arr[j];
                    arr[j] = arr[j+1];
                    arr[j+1]=temp;
                }
            }
        }

        return arr;
    }
 }

public class Bubble_Sort {
    public static void main(String[] args){
        int[] arr={5,1,4,2,8};

        Solution obj = new Solution();

        int[] answer = obj.bubbleSort(arr);
        System.out.println(Arrays.toString(answer));
    }
    
}
