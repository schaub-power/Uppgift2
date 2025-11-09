public class Main {
    public static void main(String[] args) {
        Responder responder = new Responder();
        int totalRows = 0;
        int totalLetters = 0;

        System.out.println("Type something (type 'stop' to quit):");

        while (true) {
            String input = responder.readInput();

            if (input.trim().equalsIgnoreCase("stop")) {
                break;
            }

            if (!input.trim().isEmpty()) {
                totalRows++;
                totalLetters += input.replaceAll("\\s+", "").length();
            }

            responder.respondToInput(input);
        }

        System.out.println("\n--- Summary ---");
        System.out.println("Total rows entered: " + totalRows);
        System.out.println("Total letters entered (excluding spaces): " + totalLetters);
    }
}
