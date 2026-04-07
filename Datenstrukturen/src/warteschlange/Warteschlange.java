package warteschlange;

public class Warteschlange {

	private Knoten kopf;
	private Knoten ende;

	public Warteschlange() {
		this.kopf = null;
		this.ende = null;
	}

	public boolean istLeer() {

		if (kopf == null) {
			return true;
		}
		return false;

	}

	public void enqueue(Inhalt inhalt) {

//		if (this.kopf == null) {
//			this.kopf = new Knoten(inhalt);
//			return;
//		}
//
//		Knoten k = new Knoten(inhalt);
//
//		Knoten temp = this.kopf;
//
//		while (temp.gibNaechsten() != null) {
//			temp = temp.gibNaechsten();
//		}
//
//		temp.setzeNaechster(k); 
		// Ohne ende

		Knoten k = new Knoten(inhalt);
		if (this.kopf == null) {
			this.kopf = k;
			this.ende = k;
			return;
		}

		this.ende.setzeNaechster(k);

		this.ende = k;

	}

	public Inhalt dequeue() {
		if (this.kopf == null) {
			System.out.println("Error");

			return null;
		}

		Inhalt inhalt = this.kopf.gibInhalt();
		this.kopf = this.kopf.gibNaechsten();

		return inhalt;
	}

	public int anzahlElemente() {

		int anz = 0;
		Knoten temp = this.kopf;
		while (temp != null) {
			anz++;
			temp = temp.gibNaechsten();
		}

		return anz;

	}

	public void gibWarteschlangeaus() {
		Knoten k = this.kopf;

		while (k != null) {
			System.out.println(k.gibInhalt());
			k = k.gibNaechsten();
		}

	}

}
