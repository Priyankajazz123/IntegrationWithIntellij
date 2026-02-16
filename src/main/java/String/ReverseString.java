package String;

public class ReverseString {
    public static void main(String[] args) {
        String str="priyanka";
        String revStr="";
        //using reverse loop
        for(int i=str.length()-1;i>=0;i--){
            revStr+=str.charAt(i);
        }
        System.out.println(revStr);


        //By reverse concatenation
        revStr=" ";
        for(int i=0;i<str.length();i++){
           revStr=str.charAt((i))+revStr;
        }
        System.out.println(revStr);


        //Using StringBuilder
        revStr=" ";
        StringBuilder sb=new StringBuilder(str);
        revStr=sb.reverse().toString();
        System.out.println(revStr);
    }
}
