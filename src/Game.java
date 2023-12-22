public class Game {
        int computerGuess;
        Player p1, p2, p3; //creating 3 objects to accommodation 3 players

        Game(String n1, String n2, String n3) {
            p1 = new Player(n1); //Player n1 will have
            p2 = new Player(n2);
            p3 = new Player(n3);
        }
        boolean checkWinner() {
            if (computerGuess == p1.guess) {
                System.out.println(p1.name+" wins");
                return true;
            }
            else if (computerGuess == p2.guess) {
                System.out.println(p2.name + " wins");
                return true;
            }
            else if(computerGuess == p3.guess){
                System.out.println(p3.name+ " wins");
                return true;
            }
            return false;
            }
        void launch(){
            System.out.println("Welcome to the Game");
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