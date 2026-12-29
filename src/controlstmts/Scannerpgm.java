package controlstmts;

import java.util.Scanner;

public class Scannerpgm {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		System.out.println("Enter 2 nos");
		
		Scanner sc=new Scanner(System.in);
		int a=sc.nextInt();
		int b=sc.nextInt();
		int sum=a+b;
		System.out.println(sum);
		
		System.out.println("enter a string");
		String s=sc.next();
		System.out.println(s);
		System.out.println("enter a string with space");
		sc.nextLine();
		String st=sc.nextLine();
		System.out.println(st);
		  
		System.out.println("enter a character");
		char c=sc.next().charAt(0);
		System.out.println(c);
		
		

	}

}
