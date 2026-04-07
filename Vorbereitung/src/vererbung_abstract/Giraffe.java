package vererbung_abstract;

public class Giraffe extends Animal {
	private String type;

	public Giraffe(String name, int age, String type) {
		super(name, age);
		this.type = type;
	}
	
	public void laut() {
		System.out.println("Gyraffen gerausche");
	}
	public void gibausessen() {
		System.out.println("ich esse Bleater");
	}
	
	
	
}
