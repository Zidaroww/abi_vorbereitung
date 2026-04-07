package vererbung_abstract;

public abstract class Animal implements Essen{

	private String name;
	private int age;

	public Animal(String name, int age) {
		this.name = name;
		this.age = age;
	}
	
	public abstract void laut();
//	public void laut() {
//		System.out.println("...");
//	}
	public void methode() {
		System.out.println("hallo");
	}
	
}
