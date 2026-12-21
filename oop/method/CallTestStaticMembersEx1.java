package tw.pinhan.javaproject.oop.method;

class TestStaticMembersEx1{
	static int a = 1;  //field
	
	//method
	public static void play() {
		System.out.println("play");
	}
}

public class CallTestStaticMembersEx1 {

	public static void main(String[] args) {
		System.out.println("TestStaticMembersEx1.a="+TestStaticMembersEx1.a);
		TestStaticMembersEx1.play();
	}

}
