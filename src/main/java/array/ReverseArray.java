package array;

import java.util.Arrays;

public class ReverseArray {
    public static void main(String[] args) {
        int[] arr= new int[]{1,2,3,4,5,6};
        int mid=arr.length/2;
        int start=0;
        int end= arr.length-1;
        while(start<=mid&&end>=mid){
            int temp=arr[end];
            arr[end]=arr[start];
            arr[start]=temp;
            start++;
            end--;
        }
        System.out.println(Arrays.toString(arr));
    }
}
