package File_Handling;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
public class Writing_In_File {
	public static void main(String[] args) {

	        // Existing file path
	        File file = new File("MyFolder/data.txt");

	        try {
	            FileWriter fw = new FileWriter(file); // overwrite
	            fw.write("This file already existed.\n");
	            fw.write("Now I am writing new sentences.\n");
	            fw.write("Java file handling is simple.");
	            fw.close();

	            System.out.println("Data written successfully");

	        } catch (IOException e) {
	            System.out.println("Error: " + e.getMessage());
	        
	    }
	}


}
