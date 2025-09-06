package Day12;


public class Callbyreference {

	public static void main(String[] args) {
		
		Test test=new Test();
		
		int number=100;
		System.out.println("Before method:"+number);//100
		
		test.m1(number);

		System.out.println("After method:"+number); ///100
		
		
	}

}

