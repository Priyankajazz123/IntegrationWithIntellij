package SerializationDeserialization;

import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;

public class Serialization {
    public static void main(String[] args) {
        Student s1= new Student();
        s1.name="Priyanka";
        s1.rollNo=23;
        String filePath="C:\\Users\\Priyanka Jaiswal\\Desktop\\SerializationDemo\\serialization.txt";
        try{
            FileOutputStream fos= new FileOutputStream(filePath);
            ObjectOutputStream oos= new ObjectOutputStream(fos);
            oos.writeObject(s1);
            fos.close();
            oos.close();
            System.out.println("object saved successfully");
        }
        catch (FileNotFoundException e){
            e.printStackTrace();
        }
        catch (IOException e){
            e.printStackTrace();
        }
    }
}
