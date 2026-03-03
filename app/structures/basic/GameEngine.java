package structures.basic;

public class GameEngine {
    // variable to access TurnManager
    private final TurnManager turnManager;
    public GameEngine(){
        turnManager = new TurnManager();
    }

    public TurnManager getTurnManager() {
        return turnManager;
    }
}
