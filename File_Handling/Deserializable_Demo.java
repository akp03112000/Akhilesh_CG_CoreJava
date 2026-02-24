package File_Handling;
import java.io.*;

public class Deserializable_Demo {
	
	
	    public static void main(String[] args) throws Exception {

	        FileInputStream fis = new FileInputStream("C:\\Users\\Vikash\\OneDrive - Lovely Professional University\\Desktop\\Capgemini training\\src\\File_Handling\\student.txt");
	        ObjectInputStream ois = new ObjectInputStream(fis);

	        Serializable_Demo s = (Serializable_Demo) ois.readObject();
	        System.out.println(s.id + " " + s.name);
	        
	        Serializable_Demo s1 = (Serializable_Demo) ois.readObject();
	        System.out.println(s1.id + " " + s1.name);
	        
	        Serializable_Demo s2 = (Serializable_Demo) ois.readObject();
	        System.out.println(s2.id + " " + s2.name);

	        ois.close();
	        fis.close();
	    
	}


}
