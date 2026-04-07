package aufgabe_uebung;

public class Quadrat extends Form {
	public Quadrat(int n) {
		super(n);
	}

	public String getInfo() {
		return "Das ist ein Quadrat mit der Laenge" + groesse;
	}

	public int getFlaeche() {

		return (int) Math.round(groesse * groesse);
	}
}
