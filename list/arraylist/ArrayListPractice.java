package list.arraylist;

import java.util.ArrayList;
import java.util.Arrays;
//import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;

public class ArrayListPractice {

	public static void main(String[] args) {
		
		List<String> name=new ArrayList<>();
		
		System.out.println(name);  
		
		name.add("Jeysri");
		name.add("Kaviya");
		name.add("Prithy");
		
		System.out.println(name);
		
		name.add(1,"Priya");
		
		System.out.println(name);
		
		System.out.println(name.get(2));
		
		System.out.println(name.size());
		
		name.set(2,"Sri");
		name.add("Sri");
		
		System.out.println(name);
		
		System.out.println(name.contains("sri"));
		
		name.remove(0);
		
		System.out.println(name);
		
//		name.remove(5);  Out Of Bound So Throws Error
		
		name.remove("lala"); // no error
		System.out.println(name);
		
		System.out.println(name.indexOf("Sri"));
		
		System.out.println(name.lastIndexOf("Sri"));
		
		System.out.println(name.isEmpty());
		
//		name.clear();
		
		System.out.println(name);
		
		Collections.sort(name);
		
		System.out.println(name);
		
		System.out.println(name.get(0));
		
		name.sort(Comparator.reverseOrder());
		
		System.out.println(name);
		
		Iterator<String> interobj=name.iterator();
		
		while(interobj.hasNext()) {
			
		       System.out.println(interobj.next());
		
		}
		
		
		
		
		
		
        List<Integer> Number=new ArrayList<>(Arrays.asList(1,2,3));
		
		System.out.println(Number);
		

	}

}
