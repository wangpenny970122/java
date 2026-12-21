package tw.pinhan.javaproject.oop.interfaces;

public class TextInterfacesEx2 {
	
	//Flyer flyer = new Bird();
	//Flyer flyer = new Superman();
	public static void processAction(Flyer flyer) {
		flyer.takeOff();
		flyer.fly();
		flyer.land();
	}

	public static void main(String[] args) {
		TextInterfacesEx2.processAction(new Bird());
		TextInterfacesEx2.processAction(new Superman());
	}
}