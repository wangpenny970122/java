package tw.pinhan.javaproject.oop.Exception;

public class CallTestExceptionEx2 {
	
	public void action() {
		int a = 6;
		int b = 0;
		
		try {
		System.out.println("result="+(a/b));
		}catch (ArrayIndexOutOfBoundsException e) {
		System.out.println("e1="+e);
		}catch (ArithmeticException e) {
			System.out.println("e2="+e);
		}catch (Exception e) {
			System.out.println("e3="+e);
		}finally {
			System.out.println("always run here");
		}
}
	public static void main(String[] args) {
		CallTestExceptionEx2 except2 = new CallTestExceptionEx2();
		except2.action();
	}

}
