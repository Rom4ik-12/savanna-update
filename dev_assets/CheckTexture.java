import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.File;

public class CheckTexture {
    public static void main(String[] args) throws Exception {
        BufferedImage img = ImageIO.read(new File("src/main/resources/assets/savanna_update/textures/entity/ostrich.png"));
        int width = img.getWidth();
        int height = img.getHeight();
        for (int y = 0; y < 32; y++) {
            System.out.printf("%2d: ", y);
            for (int x = 50; x < 100; x++) {
                int argb = img.getRGB(x, y);
                int a = (argb >> 24) & 0xFF;
                if (a < 128) System.out.print(".");
                else System.out.print("X");
            }
            System.out.println();
        }
    }
}
