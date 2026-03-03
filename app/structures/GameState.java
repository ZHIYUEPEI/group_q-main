package structures;

import structures.basic.GameEngine;
import structures.basic.Player;
import structures.basic.TurnManager;

/**
 * This class can be used to hold information about the on-going game.
 * Its created with the GameActor.
 * 
 * @author Dr. Richard McCreadie
 *
 */
public class GameState {
	private GameEngine gameEngine = new GameEngine();

	public GameEngine getGameEngine() {
		return gameEngine;
	}

	public boolean gameInitalised = false;
	
	public boolean something = false;

	// initial design, this will need to be refactored
	public void zeroMana(TurnManager endTurn, Player player){
		endTurn.clearMana(player);
	}
	// gamestate.gameengine.turnmanager.clearmana... should be final access in EndTurnClicked?
}
