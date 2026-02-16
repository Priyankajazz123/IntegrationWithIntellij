package array;

public class LargestAndSmallest {
    public static void main(String[] args) {
        int[] arr={45,12,98,56,39,10,71};
        int smallest=Integer.MAX_VALUE;
        int largest=Integer.MIN_VALUE;
        for(int i=0;i<arr.length;i++){
            if(arr[i]<smallest){
                smallest=arr[i];
            }
            else if(arr[i]>largest){
                largest=arr[i];
            }
        }
        System.out.println(largest+" "+smallest);
    }
}
