package controlstmts;

public class Reverse {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int n=345;
		int temp=n;
		int reverse=0;
		
		while(n>0)    //345>0        34>0   // 3>0    //0>0
		{
			 int rem=n%10;   //345%10=5     //34%10=4   //3%10=3
			 reverse=reverse*10+rem; //0+5  //5*10+4=54   //54*10+3=543
			 n=n/10; //345/10=34   //34/10=3  //3/10=0
			  
		}
		System.out.println("Reverse="+reverse);
		
		if(temp==reverse)
		{
			System.out.println("paliandrome");
		}
		else
		{
			System.out.println("not paliandrome");
		}
		
		

	}

}

