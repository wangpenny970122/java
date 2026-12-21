package tw.pinhan.javaproject.oop;

public class TestObjectEx1 extends Object{ 
	
	

	@Override
	public String toString() {
		
		return "hello";
	}

	public static void main(String[] args) {
		TestObjectEx1 test1 = new TestObjectEx1();
		System.out.println(test1);
		System.out.println(test1.toString());
	}

}
