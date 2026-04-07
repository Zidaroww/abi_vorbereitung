package one_to_zerotoone;

public class Spieler {
	private String name;

	public Spieler(String name) {
		this.name = name;
	}

	@Override
	public String toString() {
		return "[name=" + name + "]";
	}

}
