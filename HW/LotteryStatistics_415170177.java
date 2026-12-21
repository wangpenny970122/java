package tw.pinhan.javaproject.HW;

import java.util.Random;

public class LotteryStatistics_415170177 {

    public static void main(String[] args) {

        Random rand = new Random();

        int[] number = new int[42];
        int[] count = new int[42];

        // 初始化數字 1~42
        for (int i = 0; i < 42; i++) {
            number[i] = i + 1;
        }

        // 隨機產生 100000 個 1~42 的數字
        for (int i = 0; i < 100000; i++) {
            int num = rand.nextInt(42) + 1;
            count[num - 1]++;
        }

        // 1. 印出原始統計結果
        System.out.println("original data:");
        System.out.println("number count");
        System.out.println("-------------------------------------");

        for (int i = 0; i < 42; i++) {
            System.out.println(number[i] + " " + count[i]);
        }

        // 2. 氣泡排序：依照出現次數由大到小排列
        for (int i = 0; i < 41; i++) {
            for (int j = 0; j < 41 - i; j++) {

                if (count[j] < count[j + 1]) {

                    // 交換次數
                    int temp = count[j];
                    count[j] = count[j + 1];
                    count[j + 1] = temp;

                    // 同時交換對應的數字
                    temp = number[j];
                    number[j] = number[j + 1];
                    number[j + 1] = temp;
                }
            }
        }

        // 印出排序後的結果
        System.out.println("-------------------------------------");
        System.out.println("sorted data:");
        System.out.println("number count");
        System.out.println("-------------------------------------");

        for (int i = 0; i < 42; i++) {
            System.out.println(number[i] + " " + count[i]);
        }

        System.out.println("-------------------------------------");
    }
}