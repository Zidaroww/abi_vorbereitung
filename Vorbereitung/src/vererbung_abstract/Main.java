package vererbung_abstract;

public class Main {

	public static void main(String[] args) {

		Zoo z = new Zoo("Aleks's zoo", "Hockenheim");

		Gorilla go = new Gorilla("Bubi", 10, "kein raubtier");
		Giraffe gi = new Giraffe("Longneck", 15, "kein raubtier");
		Lion l = new Lion("Aleks", 19, "raubtier");

		z.addAnimal(go);
		z.addAnimal(gi);
		z.addAnimal(l);
		System.out.println(z.getAnimals());

		l.laut();

	}

}
