import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.File;

public class SwapTexture {
    public static void main(String[] args) throws Exception {
        File file = new File("src/main/resources/assets/savanna_update/textures/entity/ostrich.png");
        BufferedImage img = ImageIO.read(file);
        
        for (int y = 0; y < 8; y++) {
            for (int x = 0; x < 4; x++) {
                int px1 = img.getRGB(72 + x, y);
                int px2 = img.getRGB(76 + x, y);
                img.setRGB(72 + x, y, px2);
                img.setRGB(76 + x, y, px1);
            }
        }
        
        ImageIO.write(img, "png", file);
        System.out.println("Swapped top and bottom chest textures.");
    }
}
