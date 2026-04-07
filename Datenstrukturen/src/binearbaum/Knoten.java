package binearbaum;

public class Knoten {

	private Inhalt inhalt;
	private Knoten linkerKnoten;
	private Knoten rechterKnoten;

	public Knoten(Inhalt inhalt) {
		this.inhalt = inhalt;
		this.linkerKnoten = null;
		this.rechterKnoten = null;
	}

	public Inhalt gibInhalt() {
		return inhalt;
	}

	public void setzeInhalt(Inhalt inhalt) {
		this.inhalt = inhalt;
	}

	public Knoten gibLinkerKnoten() {
		return linkerKnoten;
	}

	public Knoten gibRechterKnoten() {
		return rechterKnoten;
	}

	public void setzeLinkerKnoten(Knoten linkerKnoten) {
		this.linkerKnoten = linkerKnoten;
	}

	public void setzeRechterKnoten(Knoten rechterKnoten) {
		this.rechterKnoten = rechterKnoten;
	}

	public boolean istBlatt() {

		if (this.linkerKnoten == null && this.rechterKnoten == null) {
			return true;
		}

		return false;
	}

	public void ausgebenDatenInorder() {
		// L-K-R

		if (this.linkerKnoten != null) {
			linkerKnoten.ausgebenDatenInorder();

		}
		System.out.println(this.inhalt);

		if (this.rechterKnoten != null) {
			rechterKnoten.ausgebenDatenInorder();

		}

	}

	public void ausgebenDatenPreorder() {
		// K-L-R

		System.out.println(this.inhalt);

		if (this.linkerKnoten != null) {
			linkerKnoten.ausgebenDatenPreorder();

		}
		if (this.rechterKnoten != null) {
			rechterKnoten.ausgebenDatenPreorder();

		}

	}

	public void ausgebenDatenPostorder() {
		// L-R-K

		if (this.linkerKnoten != null) {
			linkerKnoten.ausgebenDatenPostorder();

		}
		if (this.rechterKnoten != null) {
			rechterKnoten.ausgebenDatenPostorder();

		}
		System.out.println(this.inhalt);

	}

}
