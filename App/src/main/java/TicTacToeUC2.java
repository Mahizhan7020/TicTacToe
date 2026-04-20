import java.util.Random;

public class TicTacToeUC2 {
    // Game State Variables
    private static String player1 = "Player 1";
    private static String player2 = "Player 2";
    private static String currentPlayer;
    private static String p1Symbol;
    private static String p2Symbol;

    public static void main(String[] args) {
        performToss();
    }

    public static void performToss() {
        Random random = new Random();
        System.out.println("--- Initiating Toss ---");


        int tossResult = random.nextInt(2);


        if (tossResult == 0) {

            currentPlayer = player1;
            p1Symbol = "X";
            p2Symbol = "O";
            System.out.println(player1 + " won the toss!");
        } else {

            currentPlayer = player2;
            p2Symbol = "X";
            p1Symbol = "O";
            System.out.println(player2 + " won the toss!");
        }


        System.out.println(player1 + " is assigned: " + p1Symbol);
        System.out.println(player2 + " is assigned: " + p2Symbol);
        System.out.println("First Turn: " + currentPlayer + " (" + (currentPlayer.equals(player1) ? p1Symbol : p2Symbol) + ")");
        System.out.println("-----------------------");
    }
}
