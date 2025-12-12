import java.util.Random;

public class LogicLadder extends Game {

    @Override
    public void start(User user) {
        score = 0;
        Random r = new Random();

        System.out.println("\n🧠 LOGIC LADDER — IQ Puzzles!");

        for (int i = 0; i < 10; i++) {
            int idx = r.nextInt(QuestionBank.logic.length);
            String q = QuestionBank.logic[idx][0];
            String ans = QuestionBank.logic[idx][1];

            System.out.print("\nPuzzle: " + q + "\nAnswer: ");
            sc.nextLine();
            String userAns = sc.nextLine().trim();

            if (userAns.equalsIgnoreCase(ans)) {
                System.out.println("✔ Correct!");
                score++;
            } else {
                System.out.println("❌ Incorrect! Correct answer: "+ans);
            }
        }

        System.out.println("\n🏁 Your IQ Score: " + score);
        ScoreManager.saveScore(user.getUsername(), "Logic Ladder", score);
    }
}


