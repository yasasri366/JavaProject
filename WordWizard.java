public class WordWizard extends Game {

    private int subjectIndex;

    public WordWizard(int subjectIndex) {
        this.subjectIndex = subjectIndex - 1;
    }

    @Override
    public void start(User user) {
        score = 0;
        int userClass = user.getUserClass();

        // Class 9 = 5 → index=0, Class 10 = 6 → index=1
        int dataClassIndex = userClass - 5;

        if (dataClassIndex < 0 || dataClassIndex > 1) {
            System.out.println("⚠ Word Wizard is only available for Class 9 & 10!");
            return;
        }

        String[][] words = QuestionBank.wordWizardData[dataClassIndex][subjectIndex];

        int lives = 5;
        System.out.println("\n🔮 WORD WIZARD — Guess the word!");
        System.out.println("You have 5 lives.\n");

        for (String[] wordItem : words) {
            String word = wordItem[0];
            String clue = wordItem[1];

            boolean[] guessed = new boolean[word.length()];
            char[] display = new char[word.length()];
            for (int i = 0; i < display.length; i++) display[i] = '_';

            System.out.println("🧩 Clue: " + clue);

            while (true) {
                System.out.print("Word: ");
                for (char c : display) System.out.print(c + " ");
                System.out.print("\nGuess letter: ");

                char ch = sc.next().toLowerCase().charAt(0);
                boolean found = false;

                for (int j = 0; j < word.length(); j++) {
                    if (word.charAt(j) == ch && !guessed[j]) {
                        guessed[j] = true;
                        display[j] = ch;
                        found = true;
                    }
                }

                if (!found) {
                    lives--;
                    System.out.println("❌ Wrong! Lives left: " + lives);
                    if (lives == 0) break;
                }

                if (new String(display).equals(word)) {
                    System.out.println("✔ Correct! Word: " + word + "\n");
                    score++;
                    break;
                }
            }

            if (lives == 0) {
                System.out.println("💀 No lives left!");
                System.out.println("✔ The correct word was: " + word + "\n");
                break;
            }

        }

        System.out.println("\n🏁 Final Score: " + score);
        ScoreManager.saveScore(user.getUsername(), "Word Wizard", score);
    }
}
