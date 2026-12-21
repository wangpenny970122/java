package tw.pinhan.javaproject.oop.interfaces;

class Bird implements Flyer{

	@Override
	public void takeOff() {
		System.out.println("Bird can take off");
	}

	@Override
	public void fly() {
		System.out.println("Bird can fly");
	}

	@Override
	public void land() {
		System.out.println("Bird can land");
	}
	
}
class Superman implements Flyer{

	@Override
	public void takeOff() {
		System.out.println("Superman can take off");
	}

	@Override
	public void fly() {
		System.out.println("Superman can fly");
	}

	@Override
	public void land() {
		System.out.println("Superman can land");
	}
	
}
public class TestInterfacesEx1 {

	public static void main(String[] args) {
		Bird angryBird = new Bird();
		angryBird.takeOff();
		angryBird.fly();
		angryBird.land();
		
		Superman superman = new Superman();
		superman.takeOff();
		superman.fly();
		superman.land();

	}

}

