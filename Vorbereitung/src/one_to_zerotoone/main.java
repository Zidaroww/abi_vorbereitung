package one_to_zerotoone;

public class main {
	public static void main(String[] args) {
		Team t = new Team(new Spieler("Aleks"));
		Team t2 = new Team();
		t2.getS();
		System.out.println(t);
		System.out.println(t2.getS());
	}

}
