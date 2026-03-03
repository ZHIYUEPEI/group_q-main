package structures.basic;

public class TurnManager {
    public TurnManager(){
    }
    // function to zero mana
    public void clearMana(Player player){
        player.setMana(0);
    }
    // way to access current player
    private Player currentPlayer;
    // getter and setter for currentPlayer
    public Player getCurrentPlayer() {
        return currentPlayer;
    }
    public void setCurrentPlayer(Player currentPlayer) {
        this.currentPlayer = currentPlayer;
    }
    public void endTurn(Player player){
        clearMana(player);
        // function to end turn can call clearMana from here
    }
    public boolean isEndValid(){
        // boolean to check if endTurn is valid and executable which is accessed by GameState which triggers
        // EndTurnClicked clearMana function
        return true;

        // all of the above is to be called from EndTurnClicked
    }
    public void test(){

    }

}
