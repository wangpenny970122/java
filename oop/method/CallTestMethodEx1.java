package tw.pinhan.javaproject.oop.method;

class Building{
	//field
	int id = 1;
	String name = "Taipei 101";
	int age = 20;
	
	//method
	public void showInfo() { //不回傳 不參數
		System.out.println("id="+id);
		System.out.println("name="+name);
		System.out.println("age="+age);
	}
			
}
public class CallTestMethodEx1 {

	public static void main(String[] args) {
		Building myBuilding = new Building();
		myBuilding.showInfo();
		System.out.println("finish");
	

	}

}
