package arrayandstring;

import java.util.Scanner;

public class VowelCount {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		System.out.println("Enter a string");
		Scanner sc=new Scanner(System.in);
		String st=sc.next().toLowerCase();
		VowelCount c=new VowelCount();
		c.vowelCount(st);

	}

	public void vowelCount(String st) {
		int count=0;
		for(int i=0;i<st.length();i++)
		{
			if(st.charAt(i)=='a'||st.charAt(i)=='e'||st.charAt(i)=='i'||st.charAt(i)=='o'||st.charAt(i)=='u')
			{
				count++;
			}
		}
		
		System.out.println("VowelCount="+count);
		
		
	}

}

