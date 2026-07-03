import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.File;

public class AddBorder {
    public static void main(String[] args) throws Exception {
        File file = new File("src/main/resources/assets/savanna_update/textures/entity/ostrich.png");
        BufferedImage img = ImageIO.read(file);
        
        // The side faces are 64..71 and 76..83.
        // The existing black borders are at 64 and 76.
        // We need to add black borders at 71 and 83.
        // We can just copy the column of pixels from 64 to 71, and 76 to 83.
        for (int y = 8; y < 13; y++) {
            img.setRGB(71, y, img.getRGB(64, y));
            img.setRGB(83, y, img.getRGB(76, y));
        }
        
        // Also the top and bottom faces might need borders?
        // Top face is 72..75, y=0..7.
        // Bottom face is 76..79, y=0..7.
        // Let's just leave them as is for now.
        
        ImageIO.write(img, "png", file);
        System.out.println("Added borders to side faces.");
    }
}
