package Object_class;

public class hashCode_roll_number {
	
	    String name;

	    hashCode_roll_number(String name) {
	        this.name = name;
	    }

	    int getRollNumber() {
	        return Math.abs(this.hashCode());
	    }
	


    public static void main(String[] args) {

        for (int i = 1; i <= 50; i++) {
        	hashCode_roll_number s = new hashCode_roll_number("Student" + i);
            System.out.println("Name: " + s.name +
                               " | Roll No: " + s.getRollNumber());
        }
    }
}

