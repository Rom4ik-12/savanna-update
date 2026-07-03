import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.File;

public class MoveLock {
    public static void main(String[] args) throws Exception {
        File file = new File("src/main/resources/assets/savanna_update/textures/entity/ostrich.png");
        BufferedImage img = ImageIO.read(file);
        
        // 1. Copy the lock from x=72..75, y=8..12
        int[][] lockPixels = new int[5][4];
        for (int y = 0; y < 5; y++) {
            for (int x = 0; x < 4; x++) {
                lockPixels[y][x] = img.getRGB(72 + x, 8 + y);
            }
        }
        
        // 2. Overwrite the old lock with wood from x=66..69 (which is yellow wood)
        for (int y = 0; y < 5; y++) {
            for (int x = 0; x < 4; x++) {
                img.setRGB(72 + x, 8 + y, img.getRGB(66 + x, 8 + y));
            }
        }
        
        // 3. Paste the lock into the center of the long face (Right Face x=64..71 -> center is 66..69)
        for (int y = 0; y < 5; y++) {
            for (int x = 0; x < 4; x++) {
                img.setRGB(66 + x, 8 + y, lockPixels[y][x]);
            }
        }
        
        // Also paste it onto the Left Face (x=76..83 -> center is 78..81) so both sides have a lock!
        for (int y = 0; y < 5; y++) {
            for (int x = 0; x < 4; x++) {
                img.setRGB(78 + x, 8 + y, lockPixels[y][x]);
            }
        }
        
        ImageIO.write(img, "png", file);
        System.out.println("Moved lock to the side faces.");
    }
}
