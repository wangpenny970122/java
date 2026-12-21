package tw.pinhan.javaproject.oop.Exception;

public class CallTestExceptionEx1 {
	
	public void printMsg() {
		try {
		int[] data = {1,2,3,4,5,6};
		for (int i =0;i<=6;i++) {
			System.out.println("data["+i+"]="+data[i]);
		}
		}catch(ArrayIndexOutOfBoundsException e) {
			System.out.println("e:"+e);
		
		}
	}

	public static void main(String[] args) {
		CallTestExceptionEx1 except1 = new CallTestExceptionEx1();
		except1.printMsg();

	}

}
