package ImageHandler;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.HashMap;
import java.util.stream.Stream;

public class ImageHandler {
    /**
     * Gets all the .png images from the provided directory
     *
     * @param directory the directory you want to scan for .png images
     * @return a map of all the images in the directory with the extension .png, stored beside their fileName
     */
    public static HashMap<String, BufferedImage> getAllPNG(String directory) {
        HashMap<String, BufferedImage> result = new HashMap<>();

        try (Stream<Path> paths = Files.walk(Paths.get(directory))) {
            paths.filter(Files::isRegularFile)
                    .forEach((file) -> {
                        String fileName = String.valueOf(file.getFileName());
                        String fileExtension = fileName.substring(fileName.length() - 4);

                        if (fileExtension.equals(".png")) {
                            try {
                                result.put(fileName, ImageIO.read(new File(file.toUri())));
                            } catch (IOException e) {
                                throw new RuntimeException(e);
                            }
                        }
                    });
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        return result;
    }

    public static void saveImage(BufferedImage image, String outputDir, String name) {
        try {
            ImageIO.write(image, "png", new File(outputDir, name));
            System.out.println("Saved " + name + " to " + outputDir);
        } catch (IOException e) {
            throw new UncheckedIOException(String.format("While saving image %s", name), e);
        }
    }
}