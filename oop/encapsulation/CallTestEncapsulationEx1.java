package tw.pinhan.javaproject.oop.encapsulation;

class Person{
	private String name="Mary";
	private int age = 18;
	public int weight = 45 ;
	
	public void showInfo() {
		System.out.println("name="+name);
		System.out.println("age="+age);
		System.out.println("weight="+weight);
	}
}
public class CallTestEncapsulationEx1 {

	public static void main(String[] args) {
		Person you = new Person();
		
		//System.out.println("name="+you.name); //error
		//system.out.println("age="+you.age); //error
		System.out.println("weight="+you.weight);
		
		you.showInfo();
		
	}

}
