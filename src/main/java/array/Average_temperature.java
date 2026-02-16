package array;

import java.util.Scanner;

public class Average_temperature {
    //int[] arr;
    int avg=0;
    public void avgTemperature(int n){
        Scanner sc= new Scanner(System.in);
        int[] arr=new int[n];
        int total=0;
        for(int i=1;i<=n;i++){
            System.out.print("Day " +i+"'s highest temperature: ");
            int num= sc.nextInt();
            arr[i-1]=num;
            total+=num;
        }
        avg=total/n;
        System.out.println("Average Temperature: "+avg);
        for(int i=1;i<=n;i++){
            if(avg<arr[i-1]){
                System.out.println("Day "+i+"'s temperature is higher than avg temperature");
            }
        }
    }

    public static void main(String[] args) {
        Average_temperature avgtemp= new Average_temperature();
        Scanner sc= new Scanner(System.in);
        System.out.println("provide number of days: ");
        int days= sc.nextInt();
        avgtemp.avgTemperature(days);
    }
}
