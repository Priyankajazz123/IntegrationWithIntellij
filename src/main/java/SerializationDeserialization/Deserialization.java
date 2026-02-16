package SerializationDeserialization;

import java.io.*;

public class Deserialization {
    public static void main(String[] args) {
        String filePath="C:\\Users\\Priyanka Jaiswal\\Desktop\\SerializationDemo\\serialization.txt";
        try{
            FileInputStream fis= new FileInputStream(filePath);
            ObjectInputStream ois = new ObjectInputStream(fis);
            Student s1= (Student)ois.readObject();
            System.out.println(s1.name);
        }
        catch (FileNotFoundException | ClassNotFoundException e){
            System.out.println(e);
        }
        catch (IOException e){
            System.out.println(e);
        }
    }
}
