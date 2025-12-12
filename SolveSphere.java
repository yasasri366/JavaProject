public class SolveSphere extends Game {

    @Override
    public void start(User user) {
        score = 0;
        int userClass = user.getUserClass();

        System.out.println("\n🧮 SOLVESPHERE — Maths Battle!");

        String[][] q;

        if (userClass == 5) q = QuestionBank.math9;
        else if (userClass == 6) q = QuestionBank.math10;
        else {
            System.out.println("⚠ Math game only for Class 9 & 10!");
            return;
        }

        for (String[] qa : q) {
            System.out.print(qa[0] + " ");
            String ans = sc.next();

            if (ans.equals(qa[1])) {
                System.out.println("✔ Correct!");
                score++;
            } else {
                System.out.println("❌ Wrong! Correct answer: "+qa[1]);
            }
        }

        System.out.println("\n🏁 Math Score: " + score);
        ScoreManager.saveScore(user.getUsername(), "SolveSphere", score);
    }}

