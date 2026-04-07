package binearbaum;

public class Main {

	public static void main(String[] args) {
		Knoten a = new Knoten(new Inhalt("Bannen"));
		Knoten b = new Knoten(new Inhalt("Erdberer"));
		Knoten c = new Knoten(new Inhalt("Orange"));
		Knoten d = new Knoten(new Inhalt("Ananas"));
		Knoten e = new Knoten(new Inhalt("Tomate"));
		Knoten f = new Knoten(new Inhalt("Mandarine"));

		Binaerbaum bb = new Binaerbaum();
		bb.setzeWurzel(a);
		a.setzeLinkerKnoten(b);
		a.setzeRechterKnoten(c);
		b.setzeLinkerKnoten(d);
		b.setzeRechterKnoten(f);
		c.setzeRechterKnoten(e);
		// bb.ausgebenDatenInorder();
		bb.ausgebenDatenPreorder();
		// bb.ausgebenDatenPostorder();
	}

}
