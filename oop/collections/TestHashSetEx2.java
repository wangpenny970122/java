package tw.pinhan.javaproject.oop.collections;

import java.util.HashSet;
import java.util.LinkedHashSet;

public class TestHashSetEx2 {

	public static void main(String[] args) {
		//HashSet set2 = new HashSet();
		HashSet set2 = new LinkedHashSet();
		
		while(true) {
			int rNum = (int)(Math.random()*42)+1;
			System.out.println("rNum:"+rNum);
			set2.add(rNum);
			
			if(set2.size()==6) {
				break;
			}
		}
		System.out.println("set2:"+set2);
		
		for(Object obj:set2) {
			System.out.println("obj:"+obj);
		}

	}

}
