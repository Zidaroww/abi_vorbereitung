package stapel;

public class Stapel {

	private Knoten anfang;

	public Stapel() {
		this.anfang = null;
	}

	public boolean istLeer() {

		if (anfang == null) {
			return true;
		}
		return false;

	}

	public void push(Inhalt inhalt) {
		Knoten k = new Knoten(inhalt);

		k.setzeNaechster(this.anfang);

		this.anfang = k;

	}

	public Inhalt pop() {

		if (this.anfang == null) {
			return null;
		}

		Inhalt inhalt = this.anfang.gibInhalt();

		this.anfang = this.anfang.gibNaechsten();

		return inhalt;
	}

	public Inhalt top() {

		if (this.anfang == null) {
			return null;
		}

		return anfang.gibInhalt();

	}

	public int anzahlElemente() {

		int anz = 0;
		Knoten temp = this.anfang;
		while (temp != null) {
			anz++;
			temp = temp.gibNaechsten();
		}

		return anz;

	}

	public void gibStapelaus() {
		Knoten k = this.anfang;

		while (k != null) {
			System.out.println(k.gibInhalt());
			k = k.gibNaechsten();
		}

	}

}
