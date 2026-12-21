package tw.pinhan.javaproject.operator;

import java.io.Console;
import java.util.Arrays;

public class TestOperatorEx4 {

	public static void main(String[] args) {
		Console console = System.console();
		
		String yourName = console.readLine("Please enter your name: ");
		String yourAge = console.readLine("Please enter your age: ");
		char[] yourPasswod = console.readPassword("Please enter your password: ");
		
		console.printf("Your name :%s\n " , yourName);
		console.printf("Your age :%s\n" ,yourAge);
		
		int yourNewAge = Integer.parseInt(yourAge);
		
		console.printf("Your age2 :%d\n" ,yourAge);
		console.printf("Your password2 :%s\n" ,Arrays.toString(yourPasswod));

	}

}