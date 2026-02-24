package File_Handling;
import java.io.*;
public class Write_File {
	public static void main(String[] args) throws IOException{
		FileWriter fw = new FileWriter("data.txt");
        fw.write("Hello Akhilesh\nWelcome to File Handling");
        fw.close();
	}

}
