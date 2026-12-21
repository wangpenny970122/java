package tw.pinhan.javaproject.oop.collections;

import java.util.ArrayList;

public class TestArrayListEx1 {

	//annotation
	@SuppressWarnings({ "rawtypes", "unchecked", "removal" })
	public static void main(String[] args) {
		ArrayList list1 = new ArrayList();
		list1.add("hello");
		list1.add("world");
		list1.add(6);
		list1.add(new Integer(6));
		list1.add(3.14);
		
		System.out.println("list1:"+list1);
		System.out.println("list1.size():"+list1.size());

		for(int i=0;i<list1.size();i++) {
			System.out.println("list1.get("+i+"):"+list1.get(i));//Object
		}
	}

}
