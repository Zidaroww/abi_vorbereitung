package linkedlist_verketeteliste;

public class Knoten {

	private Inhalt inhalt;
	private Knoten next;

	public Knoten(Inhalt inhalt) {
		this.inhalt = inhalt;
		this.next = null;
	}

	public void setzeNaechster(Knoten k) {
		this.next = k;
	}

	public Knoten gibNaechsten() {
		return next;
	}

	public void setzeInhalt(Inhalt inhalt) {
		this.inhalt = inhalt;
	}

	public Inhalt gibInhalt() {
		return inhalt;
	}
	
	

}
