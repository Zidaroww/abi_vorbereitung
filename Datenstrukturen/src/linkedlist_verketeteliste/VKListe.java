package linkedlist_verketeteliste;

public class VKListe {

	private Knoten erster;

	public boolean istLeer() {

		if (erster == null) {
			return true;
		}
		return false;

	}

	public void anhengen(Inhalt inhalt) {

		Knoten k = new Knoten(inhalt);

		if (erster == null) {
			this.erster = k;
			return;
		}
		Knoten temp = this.erster;

		while (temp.gibNaechsten() != null) {
			temp = temp.gibNaechsten();
		}

		temp.setzeNaechster(k);

	}

	public void einfuegeVorne(Inhalt inhalt) {

		Knoten k = new Knoten(inhalt);

		k.setzeNaechster(this.erster);
		this.erster = k;

	}

	public int anzahlElemente() {

		int i = 0;

		Knoten temp = this.erster;
		while (temp != null) {
			i++;
			temp = temp.gibNaechsten();
		}

		return i;

	}

	public Inhalt gibInhalt(int p) {

		if (this.erster == null) {
			System.out.println("Error:Die Liste ist leer");
			return null;
		} else if (p < 0) {
			System.out.println("Error");
		}

		int i = 0;
		Knoten temp = this.erster;
		while (i < p && temp.gibNaechsten() != null) {
			i++;
			temp = temp.gibNaechsten();
		}

		return temp.gibInhalt();
	}

	public void einfuege(int p, Inhalt inhalt) {
		if (this.erster == null) {
			System.out.println("Error:Die Liste ist leer");
			return;
		} else if (p < 0) {
			System.out.println("Error");
		}

		Knoten k = new Knoten(inhalt);
		Knoten temp = this.erster;

		int i = 0;

		// p = 2
		// Knoten auf platz 3

		// 0<1 V
		// 1<1 X
		while (i < p - 1 && temp.gibInhalt() != null) {
			i++;
			temp = temp.gibNaechsten();
		}
		k.setzeNaechster(temp.gibNaechsten());
		temp.setzeNaechster(k);

	}

	public void ersetze(int p, Inhalt inhalt) {
		if (this.erster == null) {
			System.out.println("Error:Die Liste ist leer");
			return;
		}

		Knoten temp = this.erster;

		int i = 0;

		while (i < p && temp.gibNaechsten() != null) {
			i++;
			temp = temp.gibNaechsten();
		}

		temp.setzeInhalt(inhalt);

	}

	public Inhalt entferne(int p) {
		if (this.erster == null) {
			System.out.println("Error:Die Liste ist leer");
			return null;
		} else if (p < 0) {
			System.out.println("Error");
		}

		Knoten temp = this.erster;

		int i = 0;

		while (i < p - 1 && temp.gibNaechsten() != null) {
			i++;
			temp = temp.gibNaechsten();
		}

		Inhalt inhalt = temp.gibNaechsten().gibInhalt();
		temp.setzeNaechster(temp.gibNaechsten().gibNaechsten());
		return inhalt;
	}

	public Inhalt entfernenVorne() {
		if (this.erster == null) {
			System.out.println("Error:Die Liste ist leer");
			return null;
		}
		Inhalt inhalt = this.erster.gibInhalt();

		this.erster = this.erster.gibNaechsten();

		return inhalt;
	}

	public void entfernenInhalt(Inhalt inhalt) {

		if (this.erster == null) {
			System.out.println("Error:Die Liste ist leer");
			return;
		}

		Knoten temp = this.erster;

		while (temp.gibInhalt() != inhalt) {
			temp = temp.gibNaechsten();
		}
		temp.setzeInhalt(null);

	}

	public boolean enthealt(Inhalt inhalt) {
		if (this.erster == null) {
			System.out.println("Error:Die Liste ist leer");
			return false;
		}

		Knoten temp = this.erster;

		while (temp != null) {

			if (temp.gibInhalt() == inhalt) {
				return true;
			}

			temp = temp.gibNaechsten();
		}

		return false;
	}

	public void ausgebenListe() {
		Knoten temp = this.erster;

		while (temp != null) {
			System.out.println(temp.gibInhalt());
			temp = temp.gibNaechsten();
		}
	}

	public boolean enthealt(String wort) {
		if (this.erster == null) {
			System.out.println("Error:Die Liste ist leer");
			return false;
		}

		Knoten temp = this.erster;

		while (temp != null) {
			if (temp.gibInhalt().getWort().equals(wort)) {
				return true;
			}
			temp = temp.gibNaechsten();
		}

		return false;

	}

}
