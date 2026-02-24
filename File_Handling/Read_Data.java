package File_Handling;
import java.io.*;
public class Read_Data {
	public static void main(String[] args) throws IOException {

		        FileReader fr = new FileReader("data.txt");
		        int ch;
		        while ((ch = fr.read()) != -1) {
		            System.out.print((char) ch);
		        }
		        fr.close();
		    
		

	}

}
