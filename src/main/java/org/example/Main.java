import com.google.gson.Gson;
import java.util.HashMap;

public class Main {
    public static void main(String[] args) {
        HashMap<String, Integer> scores = new HashMap<>();
        scores.put("Alice", 95);
        scores.put("Bob", 88);

        Gson gson = new Gson();
        String json = gson.toJson(scores);

        System.out.println("JSON Output: " + json);
    }
}