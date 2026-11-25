package sorting;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class Filesw {
    public static void main(String[] args){
        String data  ="write this data to a file";

        try(FileOutputStream fo = new FileOutputStream("file.bin")){
                fo.write(data.getBytes());

        } catch (Exception e) {
            // TODO: handle exception
        }


       try (FileInputStream fi = new FileInputStream("Input.bin")){

        int byteData;
        while((byteData = fi.read()) != -1){
            System.out.println((char) byteData);
        }
        
       } catch (Exception e) {
        // TODO: handle exception
       }


       // for text files
       try{
            Files.write(Paths.get("out.txt"), data.getBytes(StandardCharsets.UTF_8));

            Files.write(Paths.get("piutput.txt"), data.getBytes(StandardCharsets.UTF_8));

            String content = Files.readString(Paths.get("out.txt"));
            System.out.println(content);
       }catch(Exception e){

       }

    //    //file writing
    //    try{
    //         Files.write(Paths.get("first.txt"))
    //    }
    }

      


}
