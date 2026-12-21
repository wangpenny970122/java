package tw.pinhan.javaproject.HW;

public class Fibonacci_415170177 {
    // 遞迴函數
    public static long f(int n) {

        if (n == 1) {      // 第一個數
            return 0;
        }

        if (n == 2) {      // 第二個數
            return 1;
        }

        // 遞迴公式
        return f(n - 1) + f(n - 2);
    }


	public static void main(String[] args) {
		for (int n = 1; n <= 48; n++) {
		    System.out.println("f(" + n + ") = " + f(n));
		}


	}

}
