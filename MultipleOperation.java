package internship_day1;

import java.util.Scanner;

public class MultipleOperation {
	
	public static void main(String[] args) {
		
	Scanner sc = new Scanner(System.in);
	boolean isStart=true;
	
	System.out.println("Enter first value : ");
	int a=sc.nextInt();
	System.out.println("Enter second value : ");
	int b=sc.nextInt();
	
	
	
	while(isStart)
	{
		System.out.println("Press 1.addition \n2.substraction \n3.multiplication \n 4.divisio");
		System.out.println("enter your choice : ");
		int choice = sc.nextInt();
		
		switch (choice) {
		case 1 : System.out.println("Addition is : "+addition(a,b));
		break;
		
		case 2 : System.out.println("Substraction is : "+substraction(a, b));
		break;
		
		case 3 :System.out.println("Muliplication is : "+multiplication(a, b));
		break;
		
		case 4: division(a, b);
			break;
		default : System.out.println("invalid choice");
		break;		
	   }
	  System.out.println("press y to continue or n to exit");	
	  char ch = sc.next().charAt(0);
	  if (ch == 'n' || ch =='N' )
		  isStart=false;
	  System.out.println("Thank You...");
	
	}		
	}
    public static int addition(int a,int b) {
		return a+b;
	}
    public static int substraction(int a,int b) {
		return a-b;
	}
    public static void division(int a,int b) {
    	int div = 0;
    	try {
    	 div= a/b;
    	 System.out.println("division : "+div);
		} 
    	catch (Exception e) {
			System.out.println(e);
		}
		
	}
    public static int multiplication(int a,int b) {
		return a*b;
	} 
}
