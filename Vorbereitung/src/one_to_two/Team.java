package one_to_two;

import java.util.ArrayList;

public class Team {
	// 1 Team - 2 Spieler

	private Spieler s1;
	private Spieler s2;

	public Team(Spieler s1, Spieler s2) {
		if (s1 == null || s2 == null) {
			System.out.println("Error:genau 2 Spieler");
		} else {
			this.s1 = s1;
			this.s2 = s2;
		}

	}

	@Override
	public String toString() {
		return "Team [s1=" + s1 + ", s2=" + s2 + "]";
	}

}
