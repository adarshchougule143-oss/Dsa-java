package Sorting;
import java.util.*;

class Solution{
    public int[] bubbleSort(int[] arr) {
        int n = arr.length;
        solve(arr,n);
        return arr;
    }

    private void solve(int[] arr, int n){
        if(n==1){
            return;
        }

        for(int i =0;i<n;i++){
            if(arr[i]> arr[i+1]){
                int temp = arr[i];
                arr[i]=arr[i+1];
                arr[i+1]=temp;

            }
        }

        solve(arr,n-1);
    }
}

public class RecursiveBubble_Sort {

    public static void main (String [] args){
        int [] arr = {10,7,98,45,23,12,8,4};

        Solution obj=new Solution();

        int[] answer = obj.bubbleSort(arr);

        for (int value : answer){
            System.out.print(value + " ");
        }
    }
    
}
