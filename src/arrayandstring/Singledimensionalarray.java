package arrayandstring;

import java.util.Scanner;

public class Singledimensionalarray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		int[] ar=new int[4];
//		ar[0]=65;
//		
//		System.out.println(ar[0]);
		
		System.out.println("enter numbers");
		
		Scanner sc=new Scanner(System.in);
		for(int i=0;i<=3;i++)
		{
			ar[i]=sc.nextInt();
		}
		
		
		System.out.println("entered numbers=");
		
//		for(int i=0;i<=3;i++)
//		{
//			System.out.println(ar[i]);
//		}

		
		for(int v:ar)
		{
			System.out.println(v);
		}
		
		
		
		
		

	}

}
