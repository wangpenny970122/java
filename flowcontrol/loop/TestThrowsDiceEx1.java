package tw.pinhan.javaproject.flowcontrol.loop;

public class TestThrowsDiceEx1 {

	public static void main(String[] args) {
		
		int yourLuckyNum = 3;
		
		while(true) {
			int diceNum = (int)(Math.random()*6)+1;
			System.out.println("diceNum= "+diceNum);
			System.out.println("yourLuckyNum= "+yourLuckyNum);
			
			if(diceNum==yourLuckyNum) {
				System.out.println("You win!");
				break;
		}
			System.out.println("Try again!");
		}

	}

}
