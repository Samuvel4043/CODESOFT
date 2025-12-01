package project3;

import java.util.*;

public class Atm_Function implements Atm_machine{
	List <User_Account> list ;
	
public Atm_Function(List<User_Account> list) {
	
	this.list=list;
	
}
	@Override
	public double Withdraw(int userID,int pin,double balance) {
		for(User_Account account:list)
		{
			if(userID==account.getUserID())
			{
				if(pin==account.getPin())
				{
					
					if(balance<=account.getBalance())
					{
						double newBalance=account.getBalance()-balance;
						account.setBalance(newBalance);
						System.out.println("Amount succesfully Withdrawn!"+balance);
						System.out.println("Total Balance: "+newBalance);
					return newBalance;
					}
					else {
						System.out.println("Insufficient Balance!");
						return 0;
					}
					
				}
				else {
					System.out.println("Invalid pin");
					return 0;
				}
			}
			
		}
		System.out.println("UserAcoount not found");
		return 0;
		
		
	}

	@Override
	public void Deposit(int userID,double Amount) {
		
			for(User_Account account:list)
			{
				if(userID==account.getUserID())
				{
					double newbalance=account.getBalance()+Amount;
					account.setBalance(newbalance);
					System.out.println("Money deposit succesfully");
					return;
					
				}
				
			}
			System.out.println("Invalid UserId");
			
			
	}
	
	
		
		
	

	@Override
	public double CheckBalance(int userID,int pin) {
		for(User_Account account:list)
		{
			if(userID==account.getUserID())
			{
				if(pin==account.getPin())
				{
				return	account.getBalance();
					
					 
					}
					
				
				else {
					System.out.println("Invalid pin");
					return 0;
				}
			}
			
		}
	

return 0;
	}
}

