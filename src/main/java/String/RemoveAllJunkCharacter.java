package String;

public class RemoveAllJunkCharacter {
    public static void main(String[] args) {
        String str="abv56#f%^jh#$7jnnkm^^&6788yhjhgf#^5te6urfxR$%T";
        String strNew=str.replaceAll("[^0-9a-zA-Z]","");
        System.out.println(strNew);
    }
}
