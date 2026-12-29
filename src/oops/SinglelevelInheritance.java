package oops;


class Parent
{
	int v;
	
	public void parentmthd()
	{
		System.out.println("Parent");
	}
}


class Child extends Parent
{
	
	public void chilMthd()
	{
		System.out.println("Child");
	}
}






public class SinglelevelInheritance {

	public static void main(String[] args) {
		
		Child ob=new Child();
		ob.chilMthd();
		ob.parentmthd();
		
	}

}
