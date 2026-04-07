package aufgabe_uebung;

public class Rechteck extends Quadrat {
	protected int groesse2;

	public Rechteck(int n, int m) {
		super(n);
		if (m >= 0) {
			this.groesse2 = m;
		} else {
			System.out.println("Error");
		}
	}

	public String getInfo() {
		return "Das ist ein Rechteck mit der Laenge" + groesse + "und Hohe von" + groesse2;
	}

	public int getFlaeche() {

		return (int) Math.round(groesse * groesse2);
	}

}
