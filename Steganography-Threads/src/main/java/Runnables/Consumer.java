package Runnables;

import ImageHandler.ImageHandler;
import ImagePair.ImagePair;

import java.util.Optional;
import java.util.concurrent.BlockingQueue;

public class Consumer implements Runnable {
    private final String outputDir;
    private final BlockingQueue<Optional<ImagePair>> queue;

    public Consumer(BlockingQueue<Optional<ImagePair>> queue, String outputDir) {
        this.queue = queue;
        this.outputDir = outputDir;
    }

    @Override
    public void run() {
        try {
            while (true) {
                Optional<ImagePair> item = queue.take();

                if (item.isEmpty()) {
                    System.out.println("Terminating consumer.");
                    break;
                }

                ImagePair imgPair = item.get();

                System.out.println("Consumer working...");
                Thread.sleep(5000);

                ImageHandler.saveImage(imgPair.coverImg(), outputDir, imgPair.imgName());

                System.out.println("Consumer saved an image.");
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
  }
}