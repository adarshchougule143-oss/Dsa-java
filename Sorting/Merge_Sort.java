
package Sorting;

import java.util.*;

class    MergeSortSolution{

    private void merge(int[] arr, int left, int mid, int right) {

        List<Integer> leftPart = new ArrayList<>();
        List<Integer> rightPart = new ArrayList<>();

        for (int index = left; index <= mid; index++) {
            leftPart.add(arr[index]);
        }

        for (int index = mid + 1; index <= right; index++) {
            rightPart.add(arr[index]);
        }

        int leftIndex = 0;
        int rightIndex = 0;
        int writeIndex = left;

        while (leftIndex < leftPart.size() &&
               rightIndex < rightPart.size()) {

            if (leftPart.get(leftIndex) <= rightPart.get(rightIndex)) {
                arr[writeIndex] = leftPart.get(leftIndex);
                leftIndex++;
            } else {
                arr[writeIndex] = rightPart.get(rightIndex);
                rightIndex++;
            }

            writeIndex++;
        }

        while (leftIndex < leftPart.size()) {
            arr[writeIndex] = leftPart.get(leftIndex);
            leftIndex++;
            writeIndex++;
        }

        while (rightIndex < rightPart.size()) {
            arr[writeIndex] = rightPart.get(rightIndex);
            rightIndex++;
            writeIndex++;
        }
    }

    private void mergeSortHelper(int[] arr, int left, int right) {

        if (left >= right) {
            return;
        }

        int mid = left + (right - left) / 2;

        mergeSortHelper(arr, left, mid);
        mergeSortHelper(arr, mid + 1, right);

        merge(arr, left, mid, right);
    }

    public int[] mergeSort(int[] arr) {

        int n = arr.length;

        if (n < 2) {
            return arr;
        }

        mergeSortHelper(arr, 0, n - 1);

        return arr;
    }
}

public class Merge_Sort {

    public static void main(String[] args) {

        int[] arr = {38, 27, 43, 78, 13, 10};

        MergeSortSolution obj = new MergeSortSolution();

        int[] answer = obj.mergeSort(arr);

        for (int value : answer) {
            System.out.print(value + "  ");
        }

        System.out.println();
    }
}
