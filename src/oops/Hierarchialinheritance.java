package oops;


class Animal1
{
	public void animalmthd()
	{
		System.out.println("Animal mthd");
	}
}


class Dog1 extends Animal1
{
	public void dogmthd()
	{
		System.out.println("Dog");
	}
}

class Tiger extends Animal1
{
	public void tigermthd()
	{
		System.out.println("tiger");
	}
}





public class Hierarchialinheritance {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Dog1 ob=new Dog1();
		ob.animalmthd();
		ob.dogmthd();
		
		Tiger t=new Tiger();
		t.animalmthd();
		t.tigermthd();

	}

}
