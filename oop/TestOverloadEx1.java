package tw.pinhan.javaproject.oop;

public class TestOverloadEx1 {
	
	public void sum(int x, int y) {
		System.out.println("x+y="+(x+y));
	}
	
	public void sum(double c,double d) {
		System.out.println("c+d="+(c+d));
	}

	public static void main(String[] args) {
		TestOverloadEx1 test1 = new TestOverloadEx1();
		test1.sum(3,5);
		test1.sum(3.14,6.28);
		test1.sum('a',25); //a=97
		System.out.println("finish");

	}

}
