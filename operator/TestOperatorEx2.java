package tw.pinhan.javaproject.operator;

public class TestOperatorEx2 {

	public static void main(String[] args) {
		int i=1, j;
		//j=i++;
		j = ++i;
		System.out.println("i="+i);
		System.out.println("j="+j);

		System.out.println("3>=5:" +(3>=5));
		
		System.out.println("--------------------------------");
		System.out.println("1234<<2:" +(1234<<2));	
		System.out.println("-1234<<2:" +(-1234<<2));
		
		System.out.println("1234>>2:" +(1234>>2));
		System.out.println("-1234>>2:" +(-1234>>2));
		
		System.out.println("1234>>>2:" +(1234>>>2));
		System.out.println("-1234>>>2:" +(-1234>>>2));
		
		System.out.println("--------------------------------");
		int a=3, b=5;
		System.out.println("(a<=5 && b>=3):" +(a<=5 && b>=3));
		System.out.println("!(a<=5 && b>=3):" +!(a<=5 && b>=3));
		
		System.out.println("--------------------------------");
		int age = 20;
		String result = (age >=18)?"adult":"child";
		System.out.println("result="+result);
	}

<<<<<<< HEAD
}
=======
}
>>>>>>> e2bb063c558ecfd2fe6e14cc7afada0dc7eba59e
