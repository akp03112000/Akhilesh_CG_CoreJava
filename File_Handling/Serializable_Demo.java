package File_Handling;
import java.io.Serializable;
import java.io.*;
public class Serializable_Demo implements Serializable {
	

	    int id;
	    String name;

	    Serializable_Demo(int id, String name) {
	        this.id = id;
	        this.name = name;
	    }
	    
	        public static void main(String[] args) throws Exception {

	        	Serializable_Demo s1 = new Serializable_Demo(101, "Akhilesh");
	        	Serializable_Demo s2 = new Serializable_Demo(102, "Saumli");
              	Serializable_Demo s3 = new Serializable_Demo(103, "Saumli");

	            FileOutputStream fos = new FileOutputStream("C:\\Users\\Vikash\\OneDrive - Lovely Professional University\\Desktop\\Capgemini training\\src\\File_Handling\\student.txt");
	            ObjectOutputStream oos = new ObjectOutputStream(fos);

	            oos.writeObject(s1);
	            oos.writeObject(s2);
	            oos.writeObject(s3);
	            

	            oos.close();
	            fos.close();

	            System.out.println("Object Serialized");

	}


}
