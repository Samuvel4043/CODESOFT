package project3;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
public class Main {
public static void main(String[] args) {
	Atm_Function atm=new Atm_Function(getData());
	Scanner scn=new Scanner(System.in);
	boolean exit=true;
	while(exit) {
	System.out.println("Enter your account number:");
	int accountNo=scn.nextInt();
	System.out.println("Enter pin");
	int pin =scn.nextInt();
	System.out.println("1.Withdraw money \t 2.Check balance \t 3.Deposit \t 4.Exit");
	int choice=scn.nextInt();
	
	switch(choice) {
	case 1:System.out.println("Enter Amount");
			double amount=scn.nextDouble();
			atm.Withdraw(accountNo, pin, amount);
			break;
	case 2:System.out.println(atm.CheckBalance(accountNo, pin));
			break;
			
	case 3: System.out.println("Enter Amount");
			double amt=scn.nextDouble();
			atm.Deposit(accountNo,amt);
	
			break;
	case 4: exit=!true;
	break;
	default:System.out.println("Invalid Input");
	
	}
	}
}


private static List<User_Account> getData() {
	List<User_Account> accounts=new ArrayList();
	accounts.add(new User_Account(12345,5656,50000));
	accounts.add(new User_Account(12346,5657,40000));
	accounts.add(new User_Account(12347,5658,60000));
	accounts.add(new User_Account(12348,5659,50000));
	accounts.add(new User_Account(12349,4656,50000));
	accounts.add(new User_Account(12341,5651,50000));
	return accounts;
}
}
