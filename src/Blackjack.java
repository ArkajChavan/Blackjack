package blackjack.src;
import java.util.Scanner;
public class Blackjack {
    public static void main(String[] args) {
        print("Welcome to Blackjack");
        runGame();
    }

    public static void runGame() {
        Game g = new Game();
        // while (true) {
        //     print("Dealer's Hand is: " +  g.getDealerHand().printHand());
        //     print("Your Hand is " + g.getPlayerHand().printHand());
        //     break;
        //     // if (promptInput("Press 3 to quit", new String[]{"3"}).equals("3")) {
        //     //     break;
        //     // }
        // }
    }
    private static String promptInput(String prompt, String[] acceptedInputs) {
        Scanner s = new Scanner(System.in);
        String input;
        while (true) {
            print(prompt);
            input = s.nextLine();
            for (String a : acceptedInputs) {
                if (input.equals(a)) {
                    s.close();
                    return input;
                }
            }
        }
    }
    private static void print(String input) {
        System.out.println(input);
    }
}
