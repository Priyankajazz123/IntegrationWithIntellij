package LambdaExpression;

public class LambdaExpressionSum {
    public static void main(String[] args) {
        SumInterface sum=(num1,num2)->num1+num2;
        System.out.println(sum.add(4,78));
    }
}
