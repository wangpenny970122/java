package tw.pinhan.javaproject.oop.method;

class Calculator{
	public void plus(int x1 ,int x2 ) {
		System.out.println("x1+x2="+(x1+x2));
	}
	public int mulitiply(int x2,int y2) {
		return x2*y2;
	}
}

public class CallTestMethodEx2 {

	public static void main(String[] args) {
		Calculator casio = new Calculator();
		casio.plus(3,5);
		
		int result = casio.mulitiply(6,5);
		System.out.println("result="+result);
		
		System.out.println("finish");

	}

}
