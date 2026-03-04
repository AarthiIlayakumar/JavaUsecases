package javaUseCase;

public class BankApp 
{
	    public static void main(String[] args) 
	    {
	    	
	        Balance acc1 = new Balance(1001, "Aarthi", "Navalur", 5000);
	        
	        acc1.displayAccount();
	        
	        acc1.deposit(2000);
	        acc1.withdraw(1500);
	        
	        acc1.displayAccount();
	    }

}


