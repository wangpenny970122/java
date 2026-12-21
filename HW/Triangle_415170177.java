package tw.pinhan.javaproject.HW;

public class Triangle_415170177 {

    public static void main(String[] args) {

        // 第一部分：本機版本，倒三角形
        System.out.println("倒三角形：");

        int i = 10;

        while (i >= 1) {
            int j = 1;

            while (j <= i) {
                System.out.print("*");
                j++;
            }

            System.out.println();
            i--;
        }

        System.out.println();

        // 第二部分：GitHub 版本，正三角形
        System.out.println("正三角形：");

        int rows = 10;
        i = 1;

        while (i <= rows) {

            int j = 1;
            while (j <= rows - i) {
                System.out.print(" ");
                j++;
            }

            int k = 1;
            while (k <= 2 * i - 1) {
                System.out.print("*");
                k++;
            }

            System.out.println();
            i++;
        }
    }
}
