package p1.p1;

import java.io.File;
import java.io.IOException;

public class FileClass {
    public static void main(String[] args) {

        try {
            File file = new File("Demo.txt");
            if(file.createNewFile()){
                System.out.println("File created successfully");
            }else {
                throw new IOException("Bhai file nahi bani yarr!!!");
            }
        }catch (IOException e){

        }
    }
}
