package controlstmts;

import java.util.Scanner;

public class DigitCount {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("enter a number");
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		int count=0;
		while(n>0)
		{
			n=n/10;  //9875/10=987   987/10=98    //98/10=9  //9/10=0
			count++;  //1  //2  //3  //4
			
			
		}
		System.out.println("count="+count);
		sc.close();
	}
	

}


