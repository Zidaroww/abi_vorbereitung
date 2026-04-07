package one_to_many;

public class main {

	public static void main(String[] args) {

		Person p1 = new Person("Aleks");
		Person p2 = new Person("Daniel");

		Auto a1 = new Auto("Seat",null);
		Auto a2 = new Auto("VW",null);
		Auto a3 = new Auto("Mercedes",null);
		p1.autoHinzufuegen(a1);
		p2.autoHinzufuegen(a2);
		p1.autoHinzufuegen(a3);
		System.out.println(p1.getAutos());
	}

}
