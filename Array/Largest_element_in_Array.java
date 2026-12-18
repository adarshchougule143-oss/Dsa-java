package Array;
class Largesttt{
    public int largestelement(int[] arr ){
       int largest=arr[0];

        for(int i=1;i<arr.length;i++){
            if (arr[i]>largest){
                largest = arr[i];
            } 
        } return largest;

    }
}

public class Largest_element_in_Array {
    public static void main(String[] args){
        int [] arr={23,45,2,1,56,64,22,106};

        Largesttt solution = new Largesttt();
        int answer=solution.largestelement(arr);

        System.out.println("Largest element: " + answer);

    }
    
}
