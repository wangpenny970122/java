package tw.pinhan.javaproject.oop;

public class TestStaticBlockEx1 {
	
	private static boolean status;
	
	static {
		status = true;
		System.out.println("static initialized");
	}

	public static void main(String[] args) {
		System.out.println("TesstStaticBlockEx1.status:"+TestStaticBlockEx1.status);
		

	}

}
