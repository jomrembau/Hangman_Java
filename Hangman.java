import java.util.Scanner;

public class Hangman {
    public static void main(String[] args) {
        
        Scanner scan = new Scanner(System.in);
        String wordtoGuess = randomWord();
        String currentGuess = "";
        int numberofTries = 6;

        System.out.println("\nLet us play Hangman!\n");
        System.out.println("Press enter to continue");
        scan.nextLine();
        System.out.println("\nGuess the word: ");
        System.out.print("\t");
        for (int i = 0; i < wordtoGuess.length(); i++) {
            System.out.print("_ ");
            currentGuess = currentGuess + "_";
        }

        while (numberofTries > 0 && !currentGuess.equals(wordtoGuess)) {
            System.out.println("Number of Tries: " + numberofTries);
            System.out.println("\nEnter a letter: ");
            String userGuess = scan.nextLine().toLowerCase();

            if (!wordtoGuess.contains(userGuess)) {
                numberofTries--;
            } else {
                currentGuess = checkLetter(wordtoGuess,userGuess, currentGuess);
                System.out.println(currentGuess);
            }
        }

        if (currentGuess.equals(wordtoGuess)) {
            System.out.println("You win! You guessed the word!");
            } else {
                 System.out.println("You lose! The word was: " + wordtoGuess);
            }

        scan.close();
    }
    public static String randomWord () {
        String[]words = {"ant", "baboon", "badger", "bat", "bear","beaver", "camel", "cat", "clam", "cobra", "cougar", "coyote", "crow", "deer", "dog", "donkey", "duck", "eagle", "ferret", "fox", "frog", "goat", "goose", "hawk", "lion", "lizard", "llama", "mole", "monkey", "moose", "mouse", "mule", "newt", "otter", "owl", "panda", "parrot", "pigeon", "python", "rabbit", "ram", "rat", "raven","rhino", "salmon", "seal", "shark", "sheep", "skunk", "sloth", "snake", "spider", "stork", "swan", "tiger", "toad", "trout", "turkey","turtle", "weasel", "whale", "wolf", "wombat", "zebra"};
        double value = Math.random();
        int wordIndex = (int) (value * words.length);
        return words[wordIndex];
    }

    public static String checkLetter (String wordToGuess, String userGuess, String currentGuess) {
        String newGuess = "";
        String[] wordtoGuessList  = wordToGuess.split("");
        String[] currentGuessList  = currentGuess.split("");
        for (int i = 0 ; i < wordToGuess.length(); i ++) {
            if (currentGuessList[i].equals("_")) {
                if (wordtoGuessList[i].equals(userGuess)) {
                    newGuess = newGuess + userGuess;
                } else {
                    newGuess = newGuess + "_";
                }
            } else {
                newGuess = newGuess + currentGuessList[i];
            }
        }

        return newGuess;
    }

}
 
