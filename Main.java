import java.util.Scanner;

public class Main {
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        System.out.println("\n🔐 Welcome to Smart Learning Platform!");

        System.out.print("Enter Username: ");
        String username = sc.nextLine();

        System.out.print("Enter Email/Phone: ");
        String contact = sc.nextLine();

        System.out.print("Enter Password: ");
        String password = sc.nextLine();

        System.out.print("Enter Age: ");
        int age = sc.nextInt();

        System.out.println("\nChoose Your Class:");
        System.out.println("1) Class 5");
        System.out.println("2) Class 6");
        System.out.println("3) Class 7");
        System.out.println("4) Class 8");
        System.out.println("5) Class 9");
        System.out.println("6) Class 10");
        System.out.println("7) B.Tech");
        System.out.print("Choice: ");
        int userClass = sc.nextInt();

        User user = new User(username, contact, password, age, userClass);

        while (true) {
            if (userClass >= 1 && userClass <= 4) {
                System.out.println("\n⚠ Games for your class are being updated!");
                System.out.println("👉 Please try Class 9, 10 or B.Tech 😎");
                System.out.print("\nEnter again (5-7): ");
                userClass = sc.nextInt();
                user.setUserClass(userClass);
                continue;
            }

            if (userClass == 5 || userClass == 6)
                schoolGamesMenu(user);
            else if (userClass == 7)
                btechGamesMenu(user);
            else {
                System.out.println("Invalid Class! Exiting…");
                break;
            }
        }
    }


    public static void schoolGamesMenu(User user) {
        System.out.println("\n🎮 SCHOOL GAME MENU");
        System.out.println("1) Word Wizard");
        System.out.println("2) Smart Shot");
        System.out.println("3) SolveSphere");
        System.out.println("4) Logic Ladder");
        System.out.println("5) Exit");
        System.out.print("Your choice: ");
        int ch = sc.nextInt();

        Game game = null;

        switch (ch) {
            case 1 -> game = chooseSubjectForWord();
            case 2 -> game = new SmartShot();
            case 3 -> game = new SolveSphere();
            case 4 -> game = new LogicLadder();
            case 5 -> {
                System.out.println("👋 Goodbye!");
                System.exit(0);
            }
            default -> System.out.println("Invalid!");
        }

        if (game != null) game.start(user);
    }

    public static Game chooseSubjectForWord() {
        System.out.println("\nChoose Subject:");
        System.out.println("1) Maths");
        System.out.println("2) English");
        System.out.println("3) Science");
        System.out.println("4) Social");
        System.out.println("5) GK");
        System.out.print("Your choice: ");
        int s = sc.nextInt();
        return new WordWizard(s);
    }

    // B.Tech GAMES
    public static void btechGamesMenu(User user) {
        System.out.println("\n💻 B.TECH GAME MENU");
        System.out.println("1) Typing Test");
        System.out.println("2) Coding Quiz");
        System.out.println("3) Exit");
        System.out.print("Your choice: ");
        int ch = sc.nextInt();

        Game game = null;

        switch (ch) {
            case 1 -> game = new TypingGame();
            case 2 -> game = new CodingGame();
            case 3 -> {
                System.out.println("👋 Goodbye!");
                System.exit(0);
            }
        }

        if (game != null) game.start(user);
    }
}



