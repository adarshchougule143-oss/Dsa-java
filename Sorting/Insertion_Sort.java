package Sorting;
import java.util.*;

class Solution{
    public int[] insertionSort(int[] arr){
        int n = arr.length;

        for(int index=1;index<n;index++){
            int key = arr[index];
            int position = index-1;

            while (position>=0 && arr[position] > key ){
                arr[position + 1] = arr[position];
                position--;
            }

            arr[position + 1] = key;
        }

        return arr;
    }
}

public class Insertion_Sort {
  public static void main(String[] args){
    int [] arr = {12,11,13,5,6};

    Solution obj = new Solution();

    int[] answer = obj.insertionSort(arr);
    System.out.println(Arrays.toString(answer));
  }   
}
