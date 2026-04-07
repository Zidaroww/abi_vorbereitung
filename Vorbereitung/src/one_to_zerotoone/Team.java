package one_to_zerotoone;

import java.util.ArrayList;

public class Team {
	// 1 Team - 0..1 Spieler

	private Spieler s;

	public Team() {

	}

	public Team(Spieler s) {
		this.s = s;
	}

	public Spieler getS() {
		return s;
	}

	public void setS(Spieler s) {
		this.s = s;
	}

	@Override
	public String toString() {
		return "Team [s=" + s + "]";
	}

}
