package String;

public class SwapStrings {
    public static void main(String[] args) {
        String a="Priyanka";
        String b="Jaiswal";
        a=a+b;
        b=a.substring(0,a.length()-b.length());
        a=a.substring((b.length()));
        System.out.println(a+" "+b);
    }
}
