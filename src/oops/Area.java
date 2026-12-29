package oops;


class Shape
{
	public void area()
	{
		System.out.println("Area of shape");
	}
}



class Rectangle extends Shape
{

	@Override
	public void area() {
		// TODO Auto-generated method stub
		super.area();
		System.out.println("Area of rectangle");
	}
	
	
}

class Circle extends Shape
{

	@Override
	public void area() {
		// TODO Auto-generated method stub
		super.area();
		System.out.println("Area of circle");
	}
	
}



public class Area {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		AccessModifier ob1=new AccessModifier();
		System.out.println(ob1.b);
		System.out.println(ob1.c);
		Rectangle ob=new Rectangle();
		ob.area();
		Circle c=new Circle();
		c.area();

	}

}
