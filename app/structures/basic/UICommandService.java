package structures.basic;
import akka.actor.ActorRef;
import commands.BasicCommands;

public class UICommandService {
    // just making this barebones class so that I can add drawBoard function

    public void drawBoard(ActorRef out, Board board, int mode){
        for (int r = 0; r < board.getRows(); r++){
            for (int c = 0; c < board.getCols(); c++){
                Tile tile = board.getGameBoard().get(r).get(c);
                BasicCommands.drawTile(out, tile, mode);
                try {Thread.sleep(10);} catch (InterruptedException e) {e.printStackTrace();}
                }
            }
        }
    }
    // function to update player stats (mana to 0 etc)