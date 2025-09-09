
public class CoreJava1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int num = 5; //Primitive data type
        String name = "My Java Code";
        char letter = 'M';
        double dec = 5.6;
        boolean myCard = true;
        
        System.out.println(num +"\sis the value stored in num variable.");
        System.out.println(name);
        System.out.println(letter);
        System.out.println(dec);
        System.out.println(myCard);
        
        //Arrays
        int[] arr = new int[5]; //any value we want to add.
        arr[0]= 1;
        arr[1]= 4;
        arr[2]= 6;
        arr[3]= 7;
        arr[4]= 8;
        
        int[] arr2 = {1,4,6,7,8,9,2,3,33};
        //System.out.println(arr2[3]);
        
        //For loop
        //for(int i=0;i<arr.length;i++)
        //{
        //	System.out.println(arr[i]);
        //}
        
        for(int i=0;i<arr2.length;i++)
        {
        	System.out.println(arr2[i]);
        }
        String[] address = {"Mukul","Rastogi","Selenium"};
        
        for(int i=0; i<address.length ;i++)
        {
        	System.out.println(address[i]);
        }
        
        //Enhanced for loop
        for (String s :address)
        {
        	System.out.println(s);
        }
	}

}  
        	
        


