package Day20;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class ArrayListDemo {

	public static void main(String[] args) {
		
	
		
		ArrayList mylist = null;
		mylist.add(100);
		mylist.add(10.5);
		mylist.add("welcome");
		mylist.add('A');
		mylist.add(true);
		mylist.add(100);
		mylist.add(null);
		mylist.add(null);
		
	
		System.out.println("Size of an arraylist:"+mylist.size()); 
		
	
		System.out.println("Printing data from arraylist:"+mylist); 
		mylist.remove(5);  
		System.out.println("After removing:"+mylist);
		
	
		mylist.add(2,"java");
		System.out.println("After insertion:"+ mylist); 
	
		
		mylist.set(2,"python");
		System.out.println("After replacing:"+ mylist); 
		System.out.println(mylist.get(3));  
		
		
		
		
		System.out.println("Is arraylist empty?"+ mylist.isEmpty());
		
	
		ArrayList mylist2=new ArrayList();
		mylist2.add(100);
		mylist2.add("welcome");
				
		mylist.removeAll(mylist2);
		System.out.println("After removing multiple elements:"+mylist); 
		
	
		mylist.clear();
		System.out.println("Is arraylist empty?"+ mylist.isEmpty());  
	}
		
	


}

