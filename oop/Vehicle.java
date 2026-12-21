package tw.pinhan.javaproject.oop;

public class Vehicle {
	
	//field
	int serialNumber = 001;
	String color = "white";
	String owner = "visitor";
	String brand = "toyota";
	
	public void forward() {
		System.out.println("go forward");
		
	}
	public void backward() {
		System.out.println("go backward");
		
	}
	public void turnLeft() {
		System.out.println("turn left");
		
	}

}
