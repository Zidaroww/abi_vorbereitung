package aufgabe_uebung;

public abstract class Form {
	protected int groesse;

	public Form(int n) {
		if (n >= 0) {
			this.groesse = n;
		} else {
			System.out.println("Error");
		}
	}

	public abstract String getInfo();

	public abstract int getFlaeche();
}
