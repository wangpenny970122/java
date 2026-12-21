package tw.pinhan.javaproject.oop.encapsulation;

class TestEncapsulationEx2{
	private String name = "Mary";
	
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
}

public class CallTestEncapsulationEx2 {

	public static void main(String[] args) {
		TestEncapsulationEx2 encap1 = new TestEncapsulationEx2();
		encap1.setName("John");
		encap1.getName();
		String result = encap1.getName();
		System.out.println("result="+result);
	}

}
