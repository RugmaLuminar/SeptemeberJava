package arrayandstring;

public class Student {
	int stdid;
	String stname;
	String qualification;
	
	
	public Student(int stdid,String stname,String qualification)
	{
	  this.stdid=stdid;
		this.stname=stname;
		this.qualification=qualification;
	}
	
	public void display()
	{
		System.out.println("studentid="+stdid);
		System.out.println("Studentname="+stname);
		System.out.println("Studetqualification="+qualification);
	}
	
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Student st1=new Student(101,"Arya", "Btech");
		st1.display();
		Student st2=new Student(102, "Vishnu", "Bca");
		st2.display();
		

	}

}
