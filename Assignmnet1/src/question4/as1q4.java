package question4;
import java.util.Scanner;

class Question4{
	
static int add(int a, int b){
	
		int sum = a+b;

	return sum;
}
  
  static double add(double a, double b){
		
	double sum = a+b;

return sum;
}

static int sub(int a, int b){
	
int sum = a-b;
return sum;
}

static double sub(double a, double b){
	
	double sum = a-b;

return sum;
}
}

public class as1q4 {

	public static void main(String[] args) {

		int add1=Question4.add(3, 4);
		System.out.println("The sum of a+b is "+add1);
		
		double add2=Question4.add(85000,81000);
		System.out.println("The sum of a+b is "+add2);
		
		int sub1=Question4.sub(6, 4);
		System.out.println("The sum of a-b is "+sub1);
		
		int sub2=Question4.sub(90000,80000);
		System.out.println("The sum of a-b is "+sub2);
}
}





