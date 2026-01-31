package Assign14;

import java.util.Scanner;

public class Bank_Acount {

	public static void main(String[] args) {
		Scanner ne =new Scanner (System.in);
	    int balance =5000;
	    System.out.println("enter your amount:");
	    int withdraw =ne.nextInt();
	    
	    try {
	    	if(withdraw >balance) {
	    		throw new Exception("Insufficient balance !");
	    	
	    		
	    	}
	    	balance =balance-withdraw;
	    	System.out.println("withdrawl successful");
	    	System.out.println("Remaining balance"+balance);
	    }
	    catch(Exception e) {
	    	System.out.println(e.getMessage());
	    }
	    

	}

}
