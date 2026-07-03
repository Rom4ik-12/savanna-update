import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.File;

public class CheckLock {
    public static void main(String[] args) throws Exception {
        BufferedImage img = ImageIO.read(new File("src/main/resources/assets/savanna_update/textures/entity/ostrich.png"));
        System.out.println("Narrow face (x=72..75):");
        for (int y = 8; y < 13; y++) {
            for (int x = 72; x < 76; x++) {
                int a = img.getRGB(x, y) & 0xFFFFFF;
                System.out.printf("%06X ", a);
            }
            System.out.println();
        }
        System.out.println("Long face (x=64..71):");
        for (int y = 8; y < 13; y++) {
            for (int x = 64; x < 72; x++) {
                int a = img.getRGB(x, y) & 0xFFFFFF;
                System.out.printf("%06X ", a);
            }
            System.out.println();
        }
    }
}
