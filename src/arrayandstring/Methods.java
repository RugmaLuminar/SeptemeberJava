package arrayandstring;

public class Methods {

	public static void main(String[] args) {
	
		
		Methods ob=new Methods();
		ob.add();
		int c=ob.sub();
		System.out.println("sub="+c);
		ob.mul(20, 10);
		double div=ob.div(20, 2);
		System.out.println("div="+div);
		
	}
	
	
	//1.method without returntype and without parameter
	
	public void add()
	{
		int a=30,b=20,sum;
		sum=a+b;
		System.out.println(sum);
	}
	
	//method with returntype and without parameter
	public int sub()
	{
		int a=30,b=10,c;
		c=a-b;
		return c;
	}
	
	//method without returntype and with parameter
	
	public void mul(int a,int b)
	{
		int c=a*b;
		System.out.println("mul="+c);
	}
	
	//Method with returntype and with parameter
	
	
	public double div(double a,double b)
	{
		double div=a/b;
		return div;
	}
	

}
