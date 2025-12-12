public class SmartShot extends Game {

    @Override
    public void start(User user) {
        score = 0;
        int userClass = user.getUserClass();

        System.out.println("\n🎯 SMART SHOT — MCQ Quiz!");
        System.out.println("1 wrong answer = GAME OVER!\n");

        if (userClass == 5) {
            playQuiz(QuestionBank.smartShotClass9);
        } else if (userClass == 6) {
            playQuiz(QuestionBank.smartShotClass10);
        } else {
            System.out.println("⚠ This quiz is only for Class 9 & 10 currently!");
        }
    }

    private void playQuiz(String[][][] subjects) {

        System.out.println("Choose Subject:");
        System.out.println("1) Maths");
        System.out.println("2) English");
        System.out.println("3) Science");
        System.out.println("4) Social");
        System.out.println("5) GK");
        System.out.print("Your choice: ");
        int s = sc.nextInt() - 1;

        if (s < 0 || s > 4) {
            System.out.println("Invalid!");
            return;
        }

        String[][] qs = subjects[s];

        for (int i = 0; i < qs.length; i++) {
            System.out.println("\nQ" + (i + 1) + ") " + qs[i][0]);
            System.out.println("1) " + qs[i][1]);
            System.out.println("2) " + qs[i][2]);
            System.out.println("3) " + qs[i][3]);
            System.out.println("4) " + qs[i][4]);
            System.out.print("Answer: ");

            int ans = sc.nextInt();
            int correct = Integer.parseInt(qs[i][5]);

            if (ans == correct) {
                System.out.println("✔ Correct!");
                score++;
            } else {
                System.out.println("❌ Wrong! Correct answer: " + qs[i][correct]);
                break;
            }
        }
        System.out.println("\n🏁 Final Score: " + score);
        ScoreManager.saveScore("Student", "Smart Shot", score);
    }}


