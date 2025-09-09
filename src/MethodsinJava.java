
public class MethodsinJava {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//Why method - if you have any set of lines of code which you want to reuse everytime you can wrap all the lines
		//in one block and for that block give one name, so whenever you want to use that set up lines of code if you simply call that
		//block name, automatically all that lines of code will be executed,
    
         //Always write method outside the main block or it will get executed.
		MethodsinJava m = new MethodsinJava();
		String name = m.getData();
		System.out.println(name);
	}
	
	public String getData()
	{
		System.out.println("Hello");
		return "Mukul Rastogi";
	}

}
