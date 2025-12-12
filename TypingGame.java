import java.time.Duration;
import java.time.Instant;

public class TypingGame extends Game {

    @Override
    public void start(User user) {
        score = 0;

        System.out.println("\n⌨️ TYPING SPEED TEST");
        System.out.println("Type this text exactly:\n");
        System.out.println(QuestionBank.typingText);
        sc.nextLine();
        System.out.println("\nPress ENTER to start...");
        sc.nextLine();

        Instant start = Instant.now();
        String typed = sc.nextLine();
        Instant end = Instant.now();

        long secs = Duration.between(start, end).toSeconds();
        if (secs == 0) secs = 1;

        int correct = 0;
        String original = QuestionBank.typingText;
        for (int i = 0; i < Math.min(original.length(), typed.length()); i++) {
            if (typed.charAt(i) == original.charAt(i)) correct++;
        }
        score = correct;

        System.out.println("\n✔ Correct chars: " + correct);
        System.out.println("⏱ Time: " + secs + " sec");
        System.out.println("WPM approx: " + (correct / 5));
        System.out.println("\n🏁 Final Score: " + score);

        ScoreManager.saveScore(user.getUsername(), "Typing Test", score);
    }
}
