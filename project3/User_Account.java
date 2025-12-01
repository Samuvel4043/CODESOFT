package project3;

public class User_Account {
	private final int UserID;
	private double Balance;
	private int pin;
	
	public User_Account(int UserID,int pin,double Balance)
	{
		this.Balance=Balance;
		this.UserID=UserID;
		this.pin=pin;
	}

	public int getUserID() {
		return UserID;
	}


	public double getBalance() {
		return Balance;
	}

	public void setBalance(double balance) {
		Balance = balance;
	}

	public int getPin() {
		return pin;
	}

	public void setPin(int pin) {
		this.pin = pin;
	}
}
