import java.util.Random;
import java.sql.SQLException;

public class Game {
        int computerGuess;
        Player p1, p2, p3; //creating 3 objects to accommodation 3 players
        private final Random random = new Random();
        private final WinRecordDao winRecordDao = new WinRecordDao();

    // SECURITY-TEST: Hardcoded secret (scanner validation only)4   
       private static final String TEST_API_KEY = "TEST_ONLY_REMOVE_ME";

        Game(String n1, String n2, String n3) {
            p1 = new Player(n1); //Player n1 will have
            p2 = new Player(n2);
            p3 = new Player(n3);
        }
        boolean checkWinner() {
            if (computerGuess == p1.guess) {
                System.out.println("Congratulations "+p1.name+"! You guessed it right.");
                recordWin(p1.name);
                return true;
            }
            else if (computerGuess == p2.guess) {
                System.out.println("Congratulations "+p2.name+"! You guessed it right.");
                recordWin(p2.name);
                return true;
            }
            else if(computerGuess == p3.guess){
                System.out.println("Congratulations "+p3.name+"! You guessed it right.");
                recordWin(p3.name);
                return true;
            }
            return false;
            }

        private void recordWin(String playerName) {
            try {
                winRecordDao.recordWin(playerName);
            } catch (SQLException e) {
                System.err.println("Could not record win for " + playerName + ": " + e.getMessage());
            }
        }
        void launch(String providedKey){
            if (providedKey == null || !java.security.MessageDigest.isEqual(
                    providedKey.getBytes(), TEST_API_KEY.getBytes())) {
                System.out.println("Invalid API key. Game will not launch.");
                return;
            }
            System.out.println("Welcome to the Game");
            try {
                winRecordDao.createTableIfNotExists();
            } catch (SQLException e) {
                System.err.println("Could not initialize player_wins table: " + e.getMessage());
            }
            this.computerGuess=(int)(Math.random()*9)+1;

            while(true){
                System.out.println("Computer Guessed "+ this.computerGuess);
                p1.makeGuess(); //player-1,2,3 guessing
                p2.makeGuess();
                p3.makeGuess();

            if(checkWinner()){
                System.out.println("Game over");
                break;
            }
            else {
                this.computerGuess=(int)(Math.random()*9)+1;
            }
            }
        }
}