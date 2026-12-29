package oops;

abstract class Phone
{
	abstract public void call();
	abstract public void  msg();
	abstract public void camera();
	public void bluetooth()
	{
		System.out.println("bluetooth");
	}
	
}


class Samsung extends Phone
{

	@Override
	public void call() {
		System.out.println("samsung call");
		
	}

	@Override
	public void msg() {
		System.out.println("samsung msg");
	}

	@Override
	public void camera() {
		System.out.println("samsung camera");
		
	}
	
	
	
	
}


class Iphone extends Phone
{

	@Override
	public void call() {
		// TODO Auto-generated method stub
		System.out.println("Iphone call");
	}

	@Override
	public void msg() {
		System.out.println("iphone msg");
		
	}

	@Override
	public void camera() {
		System.out.println("Iphone camera");
		
	}
	
}






public class Abstractclass {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Samsung ob=new Samsung();
		ob.call();
		ob.msg();
		ob.bluetooth();

	}

}
