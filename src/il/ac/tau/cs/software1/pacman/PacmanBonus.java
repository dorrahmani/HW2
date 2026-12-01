package il.ac.tau.cs.software1.pacman;

import il.ac.tau.cs.software1.core.*;
import il.ac.tau.cs.software1.inventory.Collectible;

public abstract class PacmanBonus extends PacmanGameObject implements Collectible {

	protected int bonusScore = 0;

	// true once the bonus was moved into the player's inventory
	private boolean collected = false;

	public PacmanBonus(PacmanGridComponent initialPosition) {
		super(initialPosition);
	}

	public boolean isCollected() {
		return collected;
	}

	public void markCollected() {
		collected = true;
	}
}
