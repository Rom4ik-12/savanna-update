import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.File;

public class CheckColorTop {
    public static void main(String[] args) throws Exception {
        BufferedImage img = ImageIO.read(new File("src/main/resources/assets/savanna_update/textures/entity/ostrich.png"));
        for (int y = 0; y < 8; y++) {
            System.out.printf("%d: ", y);
            for (int x = 72; x < 80; x++) {
                int argb = img.getRGB(x, y);
                int r = (argb >> 16) & 0xFF;
                int g = (argb >> 8) & 0xFF;
                int b = argb & 0xFF;
                int a = (argb >> 24) & 0xFF;
                if (a == 0) System.out.print(" -- ");
                else {
                    if (r > 150 && g > 100 && b < 50) System.out.print(" YL "); // yellow
                    else if (r < 50 && g < 50 && b < 50) System.out.print(" BK "); // black
                    else System.out.print(" ?? ");
                }
            }
            System.out.println();
        }
    }
}
