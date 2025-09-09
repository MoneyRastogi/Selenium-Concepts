
public class StringinJava {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
      //String is an object that represent the sequence of characters.
		//String literal = if you have same multiple values with the same name then it will not create new object it will refer to the existing
		//String s = "Mukul Rastogi Selenium";
		//String s1 = "Mukul,Rastogi, Selenium";
		String s5 ="Hello";
		
		//By using new memory allocate operator
		  //no matter if it is a same string value it will still explicitly create new object in memory space
		String s2 = new String("Welcome");
		String s3 = new String("welcome");
		
		String s = "Mukul Rastogi Selenium";
		//String [] splittedString = s.split(" ");
		String [] splittedString = s.split("Rastogi");
		System.out.println(splittedString[0]);
		System.out.println(splittedString[1].trim());
		//System.out.println(splittedString[2]);
		//for(int i=0; i<s.length();i++)
		{
		//	System.out.println(s.charAt(i));
		}
		//Print values in reverse
		for(int i=s.length()-1;i>0;i--)
		{
			System.out.println(s.charAt(i));
		}
	}

}
