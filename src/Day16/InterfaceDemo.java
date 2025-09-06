package Day16;

interface Shape
{
	int length=10;  
	int width=20; 
	
	void circle();  
	
	default void square()
	{
		System.out.println("this is square - default method....");
	}
	
	static void rectangle()
	{
		System.out.println("this is rectangle - static method...");
	}
}



public class InterfaceDemo implements Shape
{

	public void circle()
	{
		System.out.println(" this is circle - abstract method...");
	}
	
	void triangle()
	{
		System.out.println("this is triangle..");
	}
	
	
	public static void main(String[] args) {
		
		
		InterfaceDemo  idobj=new InterfaceDemo();
		idobj.circle();  
		idobj.square(); 
		Shape.rectangle(); 
		
		System.out.println(Shape.length+Shape.width);
		//System.out.println(idobj.length+idobj.width);
		
		idobj.triangle();
		

		
		Shape sh=new InterfaceDemo();
		
		sh.circle();
		sh.square();
		//sh.rectangle(); 
		Shape.rectangle();
		//sh.triangle() ; 
		
	}

}






