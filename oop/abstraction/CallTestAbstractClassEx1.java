package tw.pinhan.javaproject.oop.abstraction;

abstract class TransportationCompany{
	public abstract void calculteFuel();
	public abstract void calculteDistance();
	}
class Truck extends TransportationCompany{
	@Override
	public void calculteFuel() {
		System.out.println("truck calculte Fuel");
	}
	@Override
	public void calculteDistance() {
		System.out.println("truck calculte Distance");
	}
}

class CargoShip extends TransportationCompany{
	@Override
	public void calculteFuel() {
		System.out.println("CargoShip calculte Fuel");
	}
	@Override
	public void calculteDistance() {
		System.out.println("CargoShip calculte Distance");
	}
}
public class CallTestAbstractClassEx1 {

	public static void main(String[] args) {
		Truck toyota = new Truck();
		toyota.calculteFuel();
		toyota.calculteDistance();
		
		CargoShip ship = new CargoShip();
		ship.calculteFuel();
		ship.calculteDistance();
		

	}

}
