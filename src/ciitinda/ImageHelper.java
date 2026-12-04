/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ciitinda;
import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.RenderingHints;
import java.awt.image.BufferedImage;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import javax.imageio.ImageIO;
import javax.swing.ImageIcon;

/**
 *
 * @author Allen
 */

public class ImageHelper {

    private static final int MAX_SIZE = 500;   // longest side stored in the database

    // Reads a picture file, shrinks it, and returns it as JPEG data (null if it fails)
    public static byte[] toBytes(File file) {
        try {
            BufferedImage original = ImageIO.read(file);
            if (original == null) {
                return null;
            }
            double scale = Math.min(1.0,
                    (double) MAX_SIZE / Math.max(original.getWidth(), original.getHeight()));
            int w = Math.max(1, (int) (original.getWidth() * scale));
            int h = Math.max(1, (int) (original.getHeight() * scale));

            BufferedImage resized = new BufferedImage(w, h, BufferedImage.TYPE_INT_RGB);
            Graphics2D g = resized.createGraphics();
            g.setColor(Color.WHITE);   // fills transparent areas of PNGs with white
            g.fillRect(0, 0, w, h);
            g.setRenderingHint(RenderingHints.KEY_INTERPOLATION,
                    RenderingHints.VALUE_INTERPOLATION_BILINEAR);
            g.drawImage(original, 0, 0, w, h, null);
            g.dispose();

            ByteArrayOutputStream out = new ByteArrayOutputStream();
            ImageIO.write(resized, "jpg", out);
            return out.toByteArray();
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }

    // Turns stored picture data back into an icon that fits inside width x height
    public static ImageIcon toIcon(byte[] data, int width, int height) {
        if (data == null || data.length == 0) {
            return null;
        }
        try {
            BufferedImage img = ImageIO.read(new ByteArrayInputStream(data));
            if (img == null) {
                return null;
            }
            double scale = Math.min((double) width / img.getWidth(),
                                    (double) height / img.getHeight());
            int w = Math.max(1, (int) (img.getWidth() * scale));
            int h = Math.max(1, (int) (img.getHeight() * scale));
            return new ImageIcon(img.getScaledInstance(w, h, Image.SCALE_SMOOTH));
        } catch (IOException e) {
            return null;
        }
    }
    
    public static File chooseImageFile(java.awt.Component parent) {
        javax.swing.JFileChooser chooser = new javax.swing.JFileChooser();
        chooser.setFileFilter(new javax.swing.filechooser.FileNameExtensionFilter(
                "Images (jpg, png, gif)", "jpg", "jpeg", "png", "gif"));
        if (chooser.showOpenDialog(parent) == javax.swing.JFileChooser.APPROVE_OPTION) {
            return chooser.getSelectedFile();
        }
        return null;
    }
}