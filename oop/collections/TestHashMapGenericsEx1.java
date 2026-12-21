package tw.pinhan.javaproject.oop.collections;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map.Entry;
import java.util.Set;

public class TestHashMapGenericsEx1 {

	public static void main(String[] args) {
		HashMap<String, String> map2 = new HashMap<String,String>();
		map2.put("name","JImmy");
		map2.put("age","18");	
		
		Set<String> keys = map2.keySet();
		Collection<String> values = map2.values();
		Set<Entry<String,String>> mappings = map2.entrySet();
		
		String name = map2.get("name");
		String age = map2.get("age");
		
		int ageValue = Integer.parseInt(age);
		
		System.out.println("keys:"+keys);
		System.out.println("value:"+values);
		System.out.println("mapping:"+mappings);
		System.out.println("name:"+name);
		System.out.println("age:"+age);
		System.out.println("ageValue+1:"+(ageValue+1));

	}

}
