package arrayandstring;

import java.util.Scanner;

public class Stringarray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String[] st=new String[3];
		
 Scanner sc=new Scanner(System.in);
 System.out.println("enter names");
 for(int i=0;i<3;i++)
 {
	 st[i]=sc.next();
 }
 
 System.out.println("entered names=");
 
 for(String data:st)
 {
	 System.out.println(data);
 }
 
 
	}

}


//153
//
//1^3+5^3+3^3=153