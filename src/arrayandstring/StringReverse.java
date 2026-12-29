package arrayandstring;

import java.util.Scanner;

public class StringReverse {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		System.out.println("enter a string");
		Scanner sc=new Scanner(System.in);
		String s=sc.next();
		String reverse="";
		for(int i=s.length()-1;i>=0;i--)
		{
			reverse=reverse+s.charAt(i);
		}
 System.out.println(reverse);
	}

	
}

//hello
//olleh