import java.io.FileWriter;
import java.io.IOException;

public class ScoreManager {

    public static void saveScore(String username, String game, int score) {
        try {
            FileWriter fw = new FileWriter("scores.txt", true);
            fw.write(username + " → " + game + " : " + score + "\n");
            fw.close();
        } catch (IOException e) {
            System.out.println("⚠ Error saving score!");
        }
    }
}



