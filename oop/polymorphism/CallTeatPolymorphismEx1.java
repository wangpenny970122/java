package tw.pinhan.javaproject.oop.polymorphism;

class Fish {
	public void swim() {
		System.out.println("fish can swim");
	}
}

class GoldFish extends Fish {
	@Override
	public void swim() {
		System.out.println("goldfish can swim slowly");
	}
	
	public void changeColor() {
		System.out.println("goldfish can change color");
	}
}

class SwordFish extends Fish {
	@Override
	public void swim() {
		System.out.println("swordfish can swim fast");
	}
	
	public void bite() {
		System.out.println("swordfish can bite");
	}
}

public class CallTeatPolymorphismEx1 {
	//Fish fish = goldFish2; => Fish fish = new GoldFish();
	//Fish fish = new SwordFish();
	public static void processAction(Fish fish) { 
		fish.swim();
		if(fish instanceof GoldFish) {
			GoldFish goldfish3 = (GoldFish)fish;
			goldfish3.changeColor();
		}
		
		if(fish instanceof SwordFish) {
			SwordFish swordfish3 = (SwordFish)fish;
			swordfish3.bite();
		}
	}

	public static void main(String[] args) {
		
//		Fish fish1 = new Fish();
//		GoldFish goldfish1 = new GoldFish();
//		fish1 = goldfish1;  
//		Fish fish1 = new GoldFish();  
//		fish1.swim();
		
//		Fish fish2 = new SwordFish();
//		fish2.swim();
		
		GoldFish goldfish2 = new GoldFish();
		CallTeatPolymorphismEx1.processAction(goldfish2);
		CallTeatPolymorphismEx1.processAction(new SwordFish());
		}
}