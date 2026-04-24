import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

public class ReadFile {
    public void main (String[] args){
        String filePath = "test.txt";
        try(BufferedReader reader = new BufferedReader(new FileReader(filePath))){
            String line;
            while((line = reader.readLine()) != null){
                System.out.println(line);
            }
        }catch (FileNotFoundException e) {
            System.out.println("tapmadim");
        }catch (IOException e){
            System.out.println("ne ise olmadi e");
        }
    }
}
