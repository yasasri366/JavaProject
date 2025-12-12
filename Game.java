import java.util.Scanner;

public abstract class Game {
    protected Scanner sc = new Scanner(System.in);
    protected int score = 0;
    public abstract void start(User user);
}

