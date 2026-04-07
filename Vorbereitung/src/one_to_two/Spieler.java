package one_to_two;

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
