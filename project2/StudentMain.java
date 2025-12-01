package project2;
import java.util.InputMismatchException;
import java.util.Scanner;
public class StudentMain{
public static void main(String[] args) {
	Scanner scn=new Scanner(System.in);
	String name = "";
	try {
	System.out.print("Enter student name:");
	 name=scn.nextLine();
	}
	catch(InputMismatchException e) {
		System.out.println(e.getMessage());
	}
	double[] marks = new double[5];
	
	Double mark = 0.0;
	int currentSubject =0;
	
	while(currentSubject<5) {
		System.out.println("Enter Subject"+ (currentSubject+1)+" mark:");
		mark = scn.nextDouble();
		marks[currentSubject] =mark;
		
		currentSubject++;
		
	}

		

	System.out.println("Student total average = "+StudentGradeCalculator.getAverage(marks));
	System.out.println("Student Grade = "+StudentGradeCalculator.getGrade(StudentGradeCalculator.getAverage(marks)));

	
	
	
	
	
}

}
