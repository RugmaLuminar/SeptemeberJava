package controlstmts;

import java.util.Scanner;

public class Armstrong {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a 3 digit number");
		int n=sc.nextInt();
		int temp=n;
		int sum=0;
		
		while(n>0)
		{
			int rem=n%10; //145%10=5   //14%10=4    //1%10=1
			sum=sum+rem*rem*rem; //0+125  //125+4*4*4   //125+64+1
			n=n/10; //145/10=14  //14/10=1   //0
			
		}
		
		System.out.println("sum="+sum);
		
		if(temp==sum)
		{
			System.out.println("Armstrong");
		}
		else
		{
			System.out.println("Not armstrong");
		}

	}

}

//145
//