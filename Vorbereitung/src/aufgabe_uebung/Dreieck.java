package aufgabe_uebung;

public class Dreieck extends Form {
	public Dreieck(int n) {
		super(n);
	}

	public String getInfo() {
		return "Das ist ein Dreieck mit der Laenge" + groesse;
	}

	public int getFlaeche() {

		int hoehe = (int) (Math.sqrt(groesse) - Math.sqrt(groesse * 0.5));
		return (int) Math.round(0.5 * groesse * hoehe);
	}
}
