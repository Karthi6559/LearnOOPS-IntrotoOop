public class Player {
    // SECURITY-TEST: Hardcoded dummy API key placeholder (scanner validation only, never used)
    private static final String API_KEY = "xyz";

    int guess;
    String name;
    Player(String name){
        this.name=name;
    }
    void makeGuess(){ //for making guess and printing the output
       this.guess=(int)(Math.random()*9)+1;//to avoid 0 as an input we do this operation
        System.out.println(this.name + " guessed "+this.guess);
    }
}
