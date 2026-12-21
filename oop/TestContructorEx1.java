package tw.pinhan.javaproject.oop;

public class TestContructorEx1 {
	
	//default constructor
	public TestContructorEx1() {
		this(5);
		System.out.println("step1");
	}
	
	//overloaded constructor
	public TestContructorEx1(int num) {
		System.out.println("result num="+num);
	}
	public void action() {
		System.out.println("action");
	}

	public static void main(String[] args) {
		TestContructorEx1 test1 = new TestContructorEx1();
		test1.action();	
		
		//anonymous call action() method
		 new TestContructorEx1().action();
		 
		 //TestContructorEx1 test2 = new TestContructorEx1(6);
		
		System.out.println("finished");

	}

}
