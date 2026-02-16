package Number;

public class SwapNumbers {
    public static void main(String[] args) {
        int num1=4;
        int num2=7;

        //Using third variable
        int temp=num1;
        num1=num2;
        num2=temp;
        System.out.println(num1+" "+num2);

        //Without using third variable
        num1=4;num2=7;
        num1=num1+num2;
        num2=num1-num2;
        num1=num1-num2;
        System.out.println(num1+" "+num2);

        //using * and / operator
        num1=4;num2=7;
        num1=num1*num2;
        num2=num1/num2;
        num1=num1/num2;
        System.out.println(num1+" "+num2);

        //As single statement
        num1=4;num2=7;
        num2=num1+num2-(num1=num2);
        System.out.println(num1+" "+num2);
    }
}
