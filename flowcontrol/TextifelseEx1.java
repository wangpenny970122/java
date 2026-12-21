package tw.pinhan.javaproject.flowcontrol;

public class TextifelseEx1 {

	public static void main(String[] args) {
		int diceNum =(int)(Math.random()*6)+1;
		int yourLuckyNum=4;
		
		System.out.println("diceNum="+diceNum);
		
		if(yourLuckyNum==diceNum) {
			System.out.println("You win!");
		}else {
			System.out.println("Try again");
		}
		System.out.println("finish");
	}

<<<<<<< HEAD
}
=======
}
>>>>>>> e2bb063c558ecfd2fe6e14cc7afada0dc7eba59e
