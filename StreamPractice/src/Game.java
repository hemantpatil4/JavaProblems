import java.util.List;

public class Game {
    private Board board;
    private List<Player> players;
    private Dice dice;
    private boolean finished;
    private Player winner;

    public Game(Board board, List<Player> players, Dice dice) {
        this.board = board;
        this.players = players;
        this.dice = dice;
        this.finished = false;
        this.winner = null;
    }

    public void play() {
        while (!finished) {
            for (Player player : players) {
                int roll = dice.roll();
                int newPos = player.getPosition() + roll;
                if (newPos > board.getSize()) {
                    newPos = player.getPosition(); // can't move
                } else {
                    newPos = board.getNextPosition(newPos);
                }
                player.setPosition(newPos);
                System.out.println(player.getName() + " rolled " + roll + " and moved to " + newPos);
                if (newPos == board.getSize()) {
                    finished = true;
                    winner = player;
                    System.out.println(player.getName() + " wins!");
                    break;
                }
            }
        }
    }

    public Player getWinner() {
        return winner;
    }
}

