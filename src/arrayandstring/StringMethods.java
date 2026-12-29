package arrayandstring;

public class StringMethods {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String s="hello";
		String s2="Welcome";
		String s3="hello welcome to luminar";
		String s4="   Hello   ";
		
		//concat
		System.out.println(s.concat(s2));
		System.out.println(3+1+s2+3+4); //4welcome34
		                                
		                                
		//contains
		
		System.out.println(s3.contains("welcome"));
		
		//.equals & .equalsignorecase
		
		System.out.println(s.equals(s4));
		System.out.println(s.equalsIgnoreCase(s4));
		
		//touppercase & tolowercase
		
		System.out.println(s.toUpperCase());
		System.out.println(s4.toLowerCase());
		
		//startswith & endswith

		System.out.println(s3.startsWith("hello"));
		System.out.println(s3.endsWith("welcome"));
		
		
		//trim()
		System.out.println(s4);
		System.out.println(s4.trim());

		
		//substring
		
		System.out.println(s3.substring(3));
		System.out.println(s3.substring(3,9));
		
		//charAt()
		
		System.out.println(s.charAt(3));
		
		
		//length
		
		System.out.println(s.length());
		
		//replace
		
		System.out.println(s3.replace("hello", "hi"));
		
		//split
		
		String [] st=s3.split(" ");
		
		for(String data:st)
		{
			System.out.println(data);
		}
		
		//tocharArray
		
		 char c[] =s.toCharArray();
		 
		 for(char cd:c)
		 {
			 System.out.println(cd);
		 }
		
		
	}

}
