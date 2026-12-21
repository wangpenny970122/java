package tw.pinhan.javaproject.HW;

<<<<<<< HEAD
public class EventOddNumber_415170177 {

	public static void main(String[] args) {

}
=======
import java.util.Random;

public class EventOddNumber_415170177 {
    public static void main(String[] args) {

        Random random = new Random();
        int number = random.nextInt(201) - 100;

        System.out.println("number = " + number);

        if (number >= 0) {
            System.out.print(number+" is Positive");

            if (number % 2 == 0) {
                System.out.println(" ,Even");
            } else {
                System.out.println(" ,Odd");
            }

        } else {
            System.out.print(number+" is Negative");

            if (number % 2 == 0) {
                System.out.println(" ,Even");
            } else {
                System.out.println(" ,Odd");
            }
        }
    }
>>>>>>> e2bb063c558ecfd2fe6e14cc7afada0dc7eba59e
}