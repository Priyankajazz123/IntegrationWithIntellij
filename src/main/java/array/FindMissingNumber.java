package array;

public class FindMissingNumber {
    public static void main(String[] args) {
        int[] arr={1,2,3,4,6,7,8};
        int missingNumber;
        int sum=0;
        int actualSum=0;
        for (int i=0;i<arr.length;i++){
            sum+=arr[i];
        }
        for(int i=1;i<=8;i++){
            actualSum+=i;
        }
        missingNumber=actualSum-sum;
        System.out.println(missingNumber);


        //Different approach
        missingNumber=0;
        for(int i=1;i<= arr.length;i++){
            if(arr[i-1]!=i)
            {
                missingNumber=i;
                break;
            }
        }
        System.out.println(missingNumber);
    }
}
