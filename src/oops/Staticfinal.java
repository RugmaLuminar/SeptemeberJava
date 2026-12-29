package oops;

public class Staticfinal {

	int id;
	String name;
	static String companyname="Luminar";
	 static final double pi=3.14;
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
 Staticfinal ob=new Staticfinal();
 System.out.println(ob.id);
 System.out.println(companyname);
 System.out.println(companyname="luminar technolab");
 System.out.println(ob.pi);
	}

}
