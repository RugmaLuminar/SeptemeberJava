package oops;



class Car
{
	public void start()
	{
		System.out.println(" car start");
	}
	
	public void speedlimit()
	{
		System.out.println("speedlimit of car");
	}
	public void color()
	{
		System.out.println("car colour");
	}
}

class Kia extends Car
{
	
	@Override
	public void color() {
		// TODO Auto-generated method stub
		super.color();
		
	}

	@Override
	public void speedlimit()
	{
		super.speedlimit();
		System.out.println("kia speedlimit");
	}
	
}



public class MethodOverriding {

	public static void main(String[] args) {
		
  
		Kia ob=new Kia();
		ob.speedlimit();
		ob.start();
		
		
	}

}
