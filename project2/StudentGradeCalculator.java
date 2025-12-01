package project2;

public class StudentGradeCalculator {

  
public static double getAverage(double arr[])
{
	double average=0.0;
	for(int i=0;i<=arr.length-1;i++)
	{
		 average += arr[i];
		
	}
	double result=average/arr.length;
	return result;
}
public static String getGrade(double marks)
{
	if(marks>90)
	{
		return "A";
	}
	else if(marks>80)
	{
		return "B";
	}
	else if(marks>60)
	{
		return "C";
	}
	else {
		return "fail";
	}
}
}
 
