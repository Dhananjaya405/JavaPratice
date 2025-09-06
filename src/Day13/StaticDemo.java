package Day13;

public class StaticDemo {

	static int a=10;   
	int b=20;    
	
	static void m1()    
	{
		System.out.println("this is m1 static method...");
	}
	
	void m2() 
	{
		System.out.println("this is m2 non-static method...");
	}
	
	
	void m()   
	{
		System.out.println(a);
		System.out.println(b);
		m1();
		m2();
	}
	
	/*public static void main(String[] args) 
	{
		//System.out.println(a);
		//m1();
		
		//System.out.println(b); // we cannot access bcoz b is non-static
		//m2();  // we cannot access bcoz m2 is non-static
		
		StaticDemo sd=new StaticDemo();
		//System.out.println(sd.b);
		//sd.m2();
		
		
		sd.m();
	
	}*/

}
