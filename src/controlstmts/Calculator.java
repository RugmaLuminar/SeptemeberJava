package controlstmts;

import java.util.Scanner;

public class Calculator {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		char c;
		do {
		System.out.println("enter 2 numbers");
		Scanner sc=new Scanner(System.in);
		int a=sc.nextInt();
		int b=sc.nextInt();
		System.out.println("enter your choice ");
		char ch=sc.next().charAt(0);
		
		switch(ch)
		{
		case '+':System.out.println("Addition="+(a+b));
		break;
		case '-':System.out.println("Subtraction="+(a-b));
		break;
		case '*':System.out.println("Mul="+(a*b));
		break;
		case '/':System.out.println("Div="+(a/b));
		break;
		default:System.out.println("invalid choice");
		}
		System.out.println("do you want to continue?Y/N");
		c=sc.next().charAt(0);
		}while(c=='Y'||c=='y');
		

	}

}


//6789
//o/p-4




