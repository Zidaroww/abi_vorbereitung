package vererbung_abstract;

import java.util.ArrayList;

public class Zoo {

	private String name;
	private String location;

	private ArrayList<Animal> animals;

	public Zoo(String name, String location) {
		this.name = name;
		this.location = location;
		this.animals = new ArrayList<>();
	}

	public void addAnimal(Animal a) {
		animals.add(a);
	}

	public void removeAnimal(Animal a) {
		animals.remove(a);
	}

	public boolean containsAnimal(Animal a) {
		return animals.contains(a);
	}

	public ArrayList<Animal> getAnimals() {
		return animals;
	}
}
