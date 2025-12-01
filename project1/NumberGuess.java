package project1;
import java.util.Random;
import java.util.Scanner;
class NumberGuess{
public static void main(String[] args) {
	Scanner scn=new Scanner(System.in);
	Random r1=new Random();
	int random=r1.nextInt(100);
	guessedNumber( scn,random);
	
	
}
public static void guessedNumber(Scanner scn,int random)
{
	int numberOftries=0;
	boolean Correct=false;
	
	while(!Correct) {
		System.out.println("Guess the number between 1-100");
		int number=scn.nextInt();
		numberOftries++;
	if(number>random) {
		System.out.println("too high");
		
	}
	else if(number<random) {
		System.out.println("too low");
	}
	else {
		Correct=true;
		System.out.println("you guessed it ");
	}
	}
	System.out.println("No.of guesses = "+numberOftries);
}
}