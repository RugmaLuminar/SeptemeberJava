package controlstmts;

public class Blooddonation {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int age=24,weight=60;
		if(age>=18)
		{
			if(weight>50)
			{
				 System.out.println("Eligible for blood donation");
			}
			else
			{
				System.out.println("Not eligible:underwight");
			}
		}
		else
		{
			System.out.println("not eligible:min age is 18");
		}

	}

}
