package oops;

class Member
{
	String name;
	int age;
	long phoneno;
	String address;
	public void printDetails()
	{
		System.out.println("Name="+name);
		System.out.println("Age="+age);
		System.out.println("Phoneno="+phoneno);
		System.out.println("Address="+address);
	}
}

class Employee extends Member
{
	String specialization;
	
}
class Manager extends Member
{
	String dept;
}


public class Inheritancepgm1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Employee emp1=new Employee();
		emp1.name="Arya";
		emp1.age=20;
		emp1.phoneno=9876433456l;
		emp1.address="Nandhanam";
		emp1.specialization="Java";
		emp1.printDetails();
		System.out.println(emp1.specialization);
		

	}

}
