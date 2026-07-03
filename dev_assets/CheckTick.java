import java.nio.file.Files;
import java.nio.file.Paths;
public class CheckTick {
    public static void main(String[] args) throws Exception {
        String content = new String(Files.readAllBytes(Paths.get("src/main/java/savannaupdate/entity/OstrichEntity.java")));
        System.out.println("Contains tick: " + content.contains("public void tick("));
    }
}
