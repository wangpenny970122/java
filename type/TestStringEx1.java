package tw.pinhan.javaproject.type;

public class TestStringEx1 {

	public static void main(String[] args) {
		String data = "abcdefghij";
		System.out.println("data.length():" + data.length());
		System.out.println("data.charAt(5):" + data.charAt(5));
		System.out.println("data.substring(8):" + data.substring(8));
		System.out.println("data.substring(3, 7):" + data.substring(3, 7));
		System.out.println("data.toUpperCase():" + data.toUpperCase());
		System.out.println("data.contains('de'):" + data.contains("de"));
		
}
}