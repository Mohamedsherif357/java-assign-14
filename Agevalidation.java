package Assign14;

public class Agevalidation {

	public static void main(String[] args) {
		        int  age =15;
		        
		        try {
		        	if(age<18) {
		        		throw new Exception("Age below 18. Registraction not  successfull");
		        	}
		        	System.out.println("registaration successful");
		        }
		        catch(Exception e) {
		        	System.out.println(e.getMessage());
		        }

	}

}
