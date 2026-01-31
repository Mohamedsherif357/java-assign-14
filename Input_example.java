package Assign14;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Input_example {

	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
	    try{
	    System.out.println("Enter an Integer:");
         int num =sc.nextInt();
         System.out.println("you enter:"+num);
	    }
	    catch(InputMismatchException e) {
	    	System.out.println("Invalid only interger number");
	    	
	    }
	    sc.close();

	}

}
