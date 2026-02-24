package File_Handling;
import java.io.*;

public class FolderAndFile{
	public static void main(String[] args) {

        // Step 1: Create Folder
        File folder = new File("MyFolder");

        if (folder.mkdir()) {
            System.out.println("Folder created successfully");
        } else {
            System.out.println("Folder already exists");
        }

        // Step 2: Create File inside the Folder
        File file = new File(folder, "data.txt");

        try {
            if (file.createNewFile()) {
                System.out.println("File created inside folder");
            } else {
                System.out.println("File already exists");
            }
        } catch (IOException e) {
            System.out.println("Error: " + e);
        }
    }
}


