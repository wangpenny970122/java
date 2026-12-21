package tw.pinhan.javaproject.type;

public class TestStringEx2 {

	public static void main(String[] args) {
		String data1 = "hello";
		String data2 = "hello";
		
		System.out.println("(data1==data2):" + (data1==data2));
		System.out.println("(data1.equals(data2)):" + (data1.equals(data2)));

		String data3 = new String("hello");
		String data4 = new String("hello");
		
		System.out.println("(data3==data4):" + (data3==data4));
		System.out.println("(data3.equals(data4)):" + (data3.equals(data4)));
	}

}
