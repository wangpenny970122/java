package tw.pinhan.javaproject.oop.Exception;

public class CallTestExceptionEx3 {
	//checked exception //unchecked exception:runtime exception
	public void processAtion(int a,int b)throws Exception,ArithmeticException{
		
		System.out.println("a/b="+(a/b));
	}

	public static void main(String[] args) {//throws Exception{
		CallTestExceptionEx3 except3 = new CallTestExceptionEx3();
		try {
			except3.processAtion(6,0);
		}catch(ArithmeticException e) {
			//e.printStackTrace();
			System.out.println("hello1");
		}catch(Exception e) {
			//e.printStackTrace();
			System.out.println("hello2");
	}
	}
}
