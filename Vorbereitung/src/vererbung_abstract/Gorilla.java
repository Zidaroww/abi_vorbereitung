package vererbung_abstract;

public class Gorilla extends Animal {
	private String type;

	public Gorilla(String name, int age, String type) {
		super(name, age);
		this.type = type;
	}

	public void laut() {
		System.out.println("Gorillen gerausche");
	}
	
	public void gibausessen() {
		System.out.println("ich esse bannanen");
	}
}
