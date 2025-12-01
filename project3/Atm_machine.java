package project3;

public interface Atm_machine {
double Withdraw(int userID,int pin,double balance);
void Deposit(int userID,double Amount);
double CheckBalance(int userID,int pin);



}
