public class Launcher {
    // SECURITY-TEST: intentionally vulnerable command-injection sink (scanner validation only, never invoked)
    private static void unsafeExample(String userInput) throws java.io.IOException {
        Runtime.getRuntime().exec(userInput);
    }

    // SECURITY-TEST: Hardcoded secret used as fallback (scanner validation only)
    private static final String DEFAULT_API_KEY = "TEST_ONLY_REMOVE_ME";

    public static void main(String[] args) {
        String apiKey = args.length > 0 ? args[0] : DEFAULT_API_KEY;
        System.out.println("Launcher started");
        System.out.println("Creating game with players: Kid, Achu, Karthick");
        Game secondGame=new Game("Kid", "Achu", "Karthick");
        secondGame.launch(apiKey);
    }
}
