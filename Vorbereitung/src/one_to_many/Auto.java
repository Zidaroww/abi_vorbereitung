package one_to_many;

public class Auto {

	private String marke;
	private Person eigentuermer;
	
	
	// ein Auto -> ein Eigentuemer
	
	public Auto(String marke, Person eigentuermer) {
		this.marke = marke;
		if (eigentuermer == null) {
			System.out.println("Fehler: Ein Auto hat immer ein eigentuemer");
		} else {
			this.eigentuermer = eigentuermer;
		}

	}

	public String getMarke() {
		return marke;
	}

	public Person getEigentuermer() {
		return eigentuermer;
	}

	public void setEigentuermer(Person eigentuermer) {
		this.eigentuermer = eigentuermer;
	}

	@Override
	public String toString() {
		return "Auto [marke=" + marke + ", eigentuermer=" + eigentuermer + "]";
	}

}
