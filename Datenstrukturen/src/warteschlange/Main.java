package warteschlange;

public class Main {

	public static void main(String[] args) {

		Warteschlange w = new Warteschlange();

		w.enqueue(new Inhalt("Bannene"));
		w.enqueue(new Inhalt("Tomatte"));
		w.enqueue(new Inhalt("Wassermelone"));
		w.enqueue(new Inhalt("Apfel"));
		w.enqueue(new Inhalt("Orange"));

		w.dequeue();//Bannane weg
		w.gibWarteschlangeaus();


	}

}
