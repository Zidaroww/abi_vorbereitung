package linkedlist_verketeteliste;

public class Inhalt {

	private String wort;

	public Inhalt(String wort) {
		this.wort = wort;
	}

	public String getWort() {
		return wort;
	}

	public void setWort(String wort) {
		this.wort = wort;
	}

	@Override
	public String toString() {
		return "Inhalt [wort=" + wort + "]";
	}
	
	

}
