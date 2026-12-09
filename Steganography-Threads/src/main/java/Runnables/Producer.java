package Runnables;

import ImagePair.ImagePair;

import java.awt.image.BufferedImage;
import java.util.Optional;
import java.util.concurrent.BlockingQueue;

public class Producer implements Runnable {
    private final BlockingQueue<Optional<ImagePair>> queue;
    private final BufferedImage coverImg;
    private final BufferedImage secretImg;
    private final String imgName;

    public Producer(BlockingQueue<Optional<ImagePair>> queue, BufferedImage coverImg, BufferedImage secretImg, String imgName) {
        this.queue = queue;
        this.coverImg = coverImg;
        this.secretImg = secretImg;
        this.imgName = imgName;
    }

    @Override
    public void run() {
        try {
            queue.put(Optional.of(
                    new ImagePair(coverImg, secretImg, imgName)
            ));
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}