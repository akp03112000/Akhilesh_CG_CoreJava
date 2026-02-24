package File_Handling;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
public class Exiting_File_Read {
	    public static void main(String[] args) {

	        File file = new File("MyFolder/data.txt");

	        try {
	            BufferedReader br = new BufferedReader(new FileReader(file));
	            String line;

	            while ((line = br.readLine()) != null) {
	                System.out.println(line);
	            }

	            br.close();

	        } catch (IOException e) {
	            System.out.println("Error: " + e.getMessage());
	        
	    }
	}


}
