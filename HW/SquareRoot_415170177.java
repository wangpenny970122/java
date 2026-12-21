package tw.pinhan.javaproject.HW;

import java.util.Scanner;

class Equation {
    int a, b, c;

    Equation(int a, int b, int c) {
        this.a = a;
        this.b = b;
        this.c = c;
    }

    void findRoot() {
        double d = b * b - 4 * a * c;

        if (d < 0) {
            System.out.println("無實根");
        } else if (d == 0) {
            double x = -b / (2.0 * a);
            System.out.println("有一個實根");
            System.out.println("x = " + x);
        } else {
            double x1 = (-b + Math.sqrt(d)) / (2.0 * a);
            double x2 = (-b - Math.sqrt(d)) / (2.0 * a);

            System.out.println("有兩個實根");
            System.out.println("x1 = " + x1);
            System.out.println("x2 = " + x2);
        }
    }
}

public class SquareRoot_415170177 {

	public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("請輸入a：");
        int a = sc.nextInt();

        System.out.print("請輸入b：");
        int b = sc.nextInt();

        System.out.print("請輸入c：");
        int c = sc.nextInt();

        Equation eq = new Equation(a, b, c);
        eq.findRoot();

        sc.close();
    }
}
