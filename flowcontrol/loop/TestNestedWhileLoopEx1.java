package tw.pinhan.javaproject.flowcontrol.loop;

public class TestNestedWhileLoopEx1 {

	public static void main(String[] args) {
		int i = 10;

		while(i >= 1) {
		    //System.out.print("i= " + i + " ");

		    int j = 1;

		    while(j <= i) {
		        System.out.print("*");
		        j++;
		    }

		    System.out.println();
		    i--;
		}
	}
}
