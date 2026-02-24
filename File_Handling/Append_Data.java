package File_Handling;
import java.io.*;

public class Append_Data {
	public void main(String[] args) throws IOException{
		FileWriter fw = new FileWriter("data.txt", true);
		fw.write("\nThis is appended text");
		fw.close();

	}

}
