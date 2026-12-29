package oops;


class Employee1
{
	private int empid;
	private String empname;
	public int getEmpid() {
		return empid;
	}
	public void setEmpid(int empid) {
		this.empid = empid;
	}
	public String getEmpname() {
		return empname;
	}
	public void setEmpname(String empname) {
		this.empname = empname;
	}
		
}


public class Encapsulation {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
  Employee1 ob=new Employee1();
  ob.setEmpid(101);
  ob.setEmpname("Arya");
  System.out.println(ob.getEmpid());
  System.out.println(ob.getEmpname());
		 
	}

}
