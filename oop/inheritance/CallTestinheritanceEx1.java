package tw.pinhan.javaproject.oop.inheritance;

class Employee{
	String name = "Mike";
	int age = 25;
	int salary = 32000;
	String department= "not";
	public int getSalary() {
		return salary;
	}
	public void showDetails() {
		System.out.println("name="+name);
		System.out.println("age="+age);
		System.out.println("salary="+salary);
		System.out.println("department="+department);
	}
}

class Engineer extends Employee{
	String skill = "coding";
	public void programming() {
		System.out.println("i can write java code");
	}
}


public class CallTestinheritanceEx1 {

	public static void main(String[] args) {
		
		Engineer softwareEngineer = new Engineer();
		softwareEngineer.showDetails();
		softwareEngineer.programming();
	}

}
