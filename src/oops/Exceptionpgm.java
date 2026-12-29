package oops;

import java.io.FileInputStream;
import java.io.FileNotFoundException;

public class Exceptionpgm {

	public static void main(String[] args) throws FileNotFoundException  {
		// TODO Auto-generated method stub
		
		FileInputStream f=new FileInputStream("E://book1.xlsx");
		
		
		
		try
		{
		int a=20,b=0;
		int c=a/b;
		System.out.println(c);
		}
		catch(Exception e)
		{
			System.out.println(e.getMessage());
		}
		
		System.out.println("end");
		
		try {
		String s=null;
		System.out.println(s.length());
		}
		catch(Exception e)
		{
			System.out.println(e.getMessage());
			System.out.println("null pointer exception");
		}
		
		finally
		{
			
		}
		System.out.println("string length");
		
		
		

	}

}
