package Basics;
import java.util.Scanner;
public class Calculator {
	public void main(String[] args) {
	Scanner input=new Scanner(System.in);

	System.out.println("Enter your first number: ");
	int num1=input.nextInt();

	System.out.println("Enter your second number number: ");
	int num2=input.nextInt();
	
	//int sum=num1+num2;
	
	System.out.println("The sum of " +num1 +" and " +num2 +" is " +(num1+num2));
	System.out.println("The product of " +num1 +" and " +num2 +" is " +(num1*num2));
	}

}
