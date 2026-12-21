package tw.pinhan.javaproject.oop.collections;

import java.util.HashMap;

public class TestHashMapEx1 {

	public static void main(String[] args) {
		HashMap map1 = new HashMap();
		map1.put("1st", "merry");
		map1.put("2nd", "christmas");
		map1.put("3rd", "merry!");
		map1.put("3rd","janet");
		
		System.out.println("map1:"+map1);

	}

}
