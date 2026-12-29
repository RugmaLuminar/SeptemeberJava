package demopkg;

public class Operators {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("-------------Arithmetic Operators-----------");
		
		int a=20;
		int b=30;
		
		System.out.println("Adition="+(a+b)); //50
		System.out.println("Sub="+(a-b));//-10
		System.out.println("Mul="+(a*b)); //600
		System.out.println("div="+(a/b)); //quotient
		System.out.println("mod="+(a%b)); //reminder
		
		
		System.out.println("-------------Assignment Operators-----------");	
		
		System.out.println(a+=b); //a=a+b;  20+30=50
		System.out.println(a-=b); //a=a-b 
		
		System.out.println("-------------Relational Operators-----------");	
		
		int v1=30,v2=10;
		
		System.out.println(v1>v2);
		System.out.println(v1>=v2);
		System.out.println(v1<v2);
		System.out.println(v1!=v2);
		System.out.println(v1==v2);
		
		
		System.out.println("-------------Logical Operators-----------");	
		
//		A    B          A&&B      A||B     !A      !B
//		T    F          F          T        F       T
//		F    T          F          T        T       F
//		F    F          F          F        T       T
//		T    T          T          T        F       F
		
		
		String un="admin";
		String pswd="admin123";
		
		System.out.println(un=="admin" && pswd=="admin12");
		System.out.println(un=="admin" || pswd=="admin12");
		System.out.println(!(un=="admin"));
		
		System.out.println("-------------Unary Operators-----------");	
		
		//++ increment by 1
		 //postincrement  preincrement
		//-- decrement by 1
		
		System.out.println(v1++); //30
		System.out.println(v1); //31
		System.out.println(++v1); //32
		
		System.out.println("-------------Ternary Operators-----------");
		
		//variablename=condition?exp1:exp2;
		
		String s=v1>v2?"v1 is greater":"v2 is greater";
		System.out.println(s);
		
		

	}

}
