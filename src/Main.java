public class Main {
    public static void main(String[] args) {
        Responder responder = new Responder();
        int totalRows = 0;
        int totalLetters = 0;
        int totalWords = 0;
        String longestWord = "";

        System.out.println("Type something (type 'stop' to quit):");

        while (true) {
            String input = responder.readInput();

            if (input.trim().equalsIgnoreCase("stop")) {
                break;
            }

            if (!input.trim().isEmpty()) {
                totalRows++;
                totalLetters += input.replaceAll("\\s+", "").length();

                String[] words = input.trim().split("\\s+");
                totalWords += words.length;

                for (String word : words) {
                    if (word.length() > longestWord.length()) {
                        longestWord = word;
                    }
                }
            }

            responder.respondToInput(input);
        }

        System.out.println("\n--- Summary ---");
        System.out.println("Total rows entered: " + totalRows);
        System.out.println("Total letters entered (excluding spaces): " + totalLetters);
        System.out.println("Total words entered: " + totalWords);
        System.out.println("Longest word entered: " + longestWord);
    }
}
