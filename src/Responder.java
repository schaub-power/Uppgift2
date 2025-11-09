import java.util.Scanner;

public class Responder {
    private final Scanner scanner;

    public Responder() {
        scanner = new Scanner(System.in);
    }

    public String readInput() {
        System.out.print("> ");
        return scanner.nextLine();
    }

    public void respondToInput(String input) {
        if (input.trim().isEmpty()) {
            System.out.println("You didn’t type anything!");
        } else if (input.trim().equalsIgnoreCase("stop")) {

        } else {
            System.out.println("You said: " + input);
        }
    }
}
