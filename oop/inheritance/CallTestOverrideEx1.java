package tw.pinhan.javaproject.oop.inheritance;


class Animal{
	String name = "aminal";
		
	public Animal() {
		System.out.println("i am an animal");
	}
	
	public void eat() {
		System.out.println("animal eat food");
	}
}
class Lion extends Animal{
	
	public Lion() {
		//this() or super() -> super()
		super();
	}
	
	@Override  //notation
	public void eat() {
		System.out.println("lion eat meat");
	}
}

class Dog extends Animal{
	
	@Override  //notation
	public void eat() {
		super.eat();  //call parent class method
		System.out.println("dog eat bone");
	}
}
public class CallTestOverrideEx1 {

	public static void main(String[] args) {
		Lion lionking = new Lion();
		lionking.eat();
		
		Dog Lucly = new Dog();
		Lucly.eat();

	}

}
