package File_Handling;
import java.io.*;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;


public class Read_An_Image1 {
	public static void main(String[] args) {
		try {
		FileInputStream fis = new FileInputStream("MyFolder/copied_image.jpg");
		int data;
		while ((data = fis.read()) != -1) {
			System.out.print((char)data);
		   	
		}
		
		fis.close();
		
		}catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
		
		
	}

	}
}
