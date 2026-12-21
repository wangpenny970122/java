package tw.pinhan.javaproject.oop.collections;

import java.util.HashSet;

public class TestHashSetEx1 {

	public static void main(String[] args) {
		HashSet set1 = new HashSet();
		set1.add("merry");
		set1.add("christmas");
		set1.add("merry");
		set1.add(6);
		set1.add(6);
		set1.add(3.14);
		
		System.out.println("set1:"+set1);
		System.out.println("set1.size():"+set1.size());

	}

}
