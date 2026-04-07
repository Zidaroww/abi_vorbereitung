package vererbung_abstract;

public class Lion extends Animal implements Essen{
	private String type;

	public Lion(String name, int age, String type) {
		super(name, age);
		this.type = type;
	}

	public void laut() {
		System.out.println("Raaaaaaaaaaaw");
	}
	
	public void gibausessen() {
		System.out.println("ich esse fleich");
	}
	

}
