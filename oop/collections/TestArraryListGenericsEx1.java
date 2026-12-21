package tw.pinhan.javaproject.oop.collections;

import java.util.ArrayList;
import java.util.Iterator;

public class TestArraryListGenericsEx1 {

	public static void main(String[] args) {
		ArrayList<String> list1 = new ArrayList<>();
		list1.add("karen");
		list1.add("John");
		list1.add("Nicholas");
		list1.add("Maki");
		list1.add("Evan");
		
		Iterator<String> i1 = list1.iterator();
		while(i1.hasNext()) {
			System.out.println("it1.next():"+i1.next());
		}

	}

}
