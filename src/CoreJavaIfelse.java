import java.util.ArrayList;

public class CoreJavaIfelse {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
	//check if array has multiple of 2	
    int[] arr3 = {1,2,4,6,7,9,10};
    
    for(int i=0;i<arr3.length;i++)
    {
    	if(arr3[i] % 2 == 0)
    	{
    		System.out.println(arr3[i]);
    		break;
    	}
    	else
    	{
    		System.out.println(arr3[i] +"\sis not the multiple of 2");
    	}
    	//ArrayList is one of the class in Java
    	//If you want to access any methods of the class you need to:
    	//Create object of the class - object.method
    	ArrayList<String> a = new ArrayList<String>();
    	a.add("Mukul");
    	a.add("Rastogi");
    	a.add("Selenium");
    	//a.remove(2);
    	System.out.println(a.get(2));
    	
    	
    }
    
	} 

}
