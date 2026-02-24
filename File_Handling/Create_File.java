package File_Handling;
import java.io.*;

public class Create_File {
	
	public static void main(String[] args) throws IOException{
		File f = new File("data.txt");
		if (f.createNewFile()) {
            System.out.println("File created");
        } else {
            System.out.println("File already exists");
        }
	}

}
