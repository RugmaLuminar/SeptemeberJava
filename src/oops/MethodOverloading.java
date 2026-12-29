package oops;

public class MethodOverloading {

	public static void main(String[] args) {
		
	MethodOverloading ob=new MethodOverloading();
	ob.add(20, 10);
	ob.add(20, 30.6);
	ob.add(20.5, 40);
	ob.add(10, 20, 30);
	
		
	}
	
	
	public void add(int a,int b)
	{
		int sum=a+b;
		System.out.println(sum);
	}
	
	
	public void add(int a,int b,int c)
	{
		int sum=a+b+c;
		System.out.println(sum);
	}
	
	
	public void add(int a,double b)
	{
		double sum=a+b;
		System.out.println(sum);
	}
	
	public void add(double a,int b)
	{
		double sum=a+b;
		System.out.println(sum);
	}

}
