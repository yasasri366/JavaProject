public class CodingGame extends Game {

    @Override
    public void start(User user) {
        score = 0;

        System.out.println("\n👨‍💻 CODING QUIZ — Choose Language");
        System.out.println("1) Java");
        System.out.println("2) C");
        System.out.println("3) Python");
        System.out.print("Choice: ");
        int lang = sc.nextInt();

        String[][] qBank;

        switch (lang) {
            case 1 -> qBank = QuestionBank.codingJava;
            case 2 -> qBank = QuestionBank.codingC;
            case 3 -> qBank = QuestionBank.codingPython;
            default -> {
                System.out.println("Invalid!");
                return;
            }
        }

        sc.nextLine(); // flush

        for (int i = 0; i < qBank.length; i++) {
            System.out.println("\nQ" + (i + 1) + ") " + qBank[i][0]);
            System.out.println("1) " + qBank[i][1]);
            System.out.println("2) " + qBank[i][2]);
            System.out.println("3) " + qBank[i][3]);
            System.out.println("4) " + qBank[i][4]);
            System.out.print("Answer: ");
            int ans = sc.nextInt();

            int correct = Integer.parseInt(qBank[i][5]);
            if (ans == correct) {
                System.out.println("✔ Correct!");
                score++;
            } else {
                System.out.println("❌ Wrong! Correct answer: "+qBank[i][correct]);
            }
        }

        System.out.println("\n🏁 FINAL SCORE: " + score);
        ScoreManager.saveScore(user.getUsername(), "Coding Quiz", score);
    }
}

