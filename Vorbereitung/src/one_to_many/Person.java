package one_to_many;

import java.util.ArrayList;

public class Person {
	private String name;

	private ArrayList<Auto> autos;

	// Eine Person -> 0..* Autos
	public Person(String name) {
		this.name = name;
		this.autos = new ArrayList<Auto>();
	}
	
	public void autoHinzufuegen(Auto auto) {
		this.autos.add(auto);
		auto.setEigentuermer(this);
	}
	
	public ArrayList<Auto> getAutos(){
		return autos;
	}

	@Override
	public String toString() {
		return "Person [name=" + name + "]";
	}
	
	
}
