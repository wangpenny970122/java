package tw.pinhan.javaproject.oop;

import tw.pinhan.javaproject.oop.Vehicle;

public class VisitorTravel {

	public static void main(String[] args) {
		Vehicle myVehicle = new Vehicle();
		System.out.println(myVehicle.serialNumber);
		System.out.println(myVehicle.color);
		System.out.println(myVehicle.owner);
		System.out.println(myVehicle.brand);
		
		myVehicle.forward();
		myVehicle.backward();
		myVehicle.turnLeft();

	}

}
