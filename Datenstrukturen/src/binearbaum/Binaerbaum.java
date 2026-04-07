package binearbaum;

public class Binaerbaum {

	private Knoten wurzel;

	public Binaerbaum() {
		this.wurzel = null;
	}

	public Binaerbaum(Knoten wurzel) {
		this.wurzel = wurzel;
	}

	public Inhalt gibWurze() {
		return this.wurzel.gibInhalt();
	}

	public void setzeWurzel(Knoten wurzel) {
		this.wurzel = wurzel;
	}

	public void ausgebenDatenInorder() {
		this.wurzel.ausgebenDatenInorder();
	}

	public void ausgebenDatenPreorder() {
		this.wurzel.ausgebenDatenPreorder();
	}

	public void ausgebenDatenPostorder() {
		this.wurzel.ausgebenDatenPostorder();
	}

}
