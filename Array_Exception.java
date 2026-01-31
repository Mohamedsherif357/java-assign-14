package Assign14;

public class Array_Exception {

	public static void main(String[] args) {
		   int []arr = {10,20,30,40,50,};
		   try {
			   System.out.println(arr[9]);
		   }
		   catch(ArrayIndexOutOfBoundsException e) {
			   System.out.println("Array index is out of integer");
		   }

	}

}
