package stapel;

public class Main {

	public static void main(String[] args) {

		Stapel s = new Stapel();

		s.push(new Inhalt("Bannene"));
		s.push(new Inhalt("Tomatte"));
		s.push(new Inhalt("Wassermelone"));
		s.push(new Inhalt("Apfel"));
		s.push(new Inhalt("Orange"));

		s.gibStapelaus();
//		System.out.println("////////////////////");
//		System.out.println(s.pop()+"weg");
//		System.out.println("////////////////////");
//		s.gibStapelaus();

	}

}
