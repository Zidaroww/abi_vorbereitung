package aufgabe_uebung;

public class Kreis extends Form {
	public Kreis(int n) {
		super(n);
	}

	public String getInfo() {
		return "Das ist ein kreis mit dem Umfang" + groesse;
	}

	public int getFlaeche() {

		return (int) Math.round((Math.PI) * Math.sqrt(groesse));
	}
}
