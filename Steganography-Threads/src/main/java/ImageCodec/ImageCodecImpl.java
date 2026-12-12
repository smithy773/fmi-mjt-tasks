package ImageCodec;

import ImageHandler.ImageHandler;
import ImagePair.ImagePair;
import Runnables.Consumer;
import Runnables.Producer;

import java.awt.image.BufferedImage;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.*;

public class ImageCodecImpl implements ImageCodec{
    public static BlockingQueue<Optional<ImagePair>> queue = new LinkedBlockingQueue<>();

    /**
     * Iterates over all files from @coverSourceDirectory and @secretSourceDirectory in a lexicographic order and
     * picks up image ones - those with extensions png. Embeds all the images from @secretSourceDirectory into the
     * corresponding images from @coverSourceDirectory. Both directories are guaranteed to have the same number of
     * images and the secret image will always be embeddable in the cover image.
     * The resulting images are saved with the name of the corresponding cover image into the @outputDirectory.
     *
     * @param coverSourceDirectory - the directory that contains the cover images
     * @param secretSourceDirectory = the directory that contains the secret images that will be embedded into the cover images
     * @param outputDirectory - the directory where the resulting embedded images will be saved
     */
    @Override
    public void embedPNGImages(String coverSourceDirectory, String secretSourceDirectory, String outputDirectory) {
        HashMap<String, BufferedImage> coverImgMap = ImageHandler.getAllPNG(coverSourceDirectory);
        List<String> sortedCoverImgNames = coverImgMap.keySet().stream()
                .sorted(String::compareToIgnoreCase)
                .toList();

        System.out.println(sortedCoverImgNames);

        HashMap<String, BufferedImage> secretImgMap = ImageHandler.getAllPNG(secretSourceDirectory);
        List<String> sortedSecretImgNames = secretImgMap.keySet().stream()
                .sorted(String::compareToIgnoreCase)
                .toList();

        System.out.println(sortedSecretImgNames);
//        Implementation with ExecutorService

        int producerCount = 2;
        int consumerCount = 4;

        ExecutorService producerExecutor = Executors.newFixedThreadPool(producerCount);
        ExecutorService consumerExecutor = Executors.newFixedThreadPool(consumerCount);

        List<Future<?>> producerFutures = new ArrayList<>();
        List<Future<?>> consumerFutures = new ArrayList<>();

//      Consumer logic
        for (int i = 0; i < consumerCount; i++) {
            Future<?> future = consumerExecutor.submit(() -> {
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

                        ImageHandler.saveImage(imgPair.coverImg(), outputDirectory, imgPair.imgName());

                        System.out.println("Consumer saved an image - " + imgPair.imgName());
                    }
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                } finally {
                    consumerExecutor.shutdown();
                    producerExecutor.shutdown();
                }
            });

            consumerFutures.add(future);
        }

        //      Shut down consumer executor
        consumerExecutor.shutdown();

//      Producer logic
        sortedCoverImgNames.forEach((imgName) -> {
            Future<?> future = producerExecutor.submit(() -> {
                try {
                    System.out.println("Adding new image pair - " + imgName);
                    queue.put(Optional.of(
                            new ImagePair(coverImgMap.get(imgName), secretImgMap.get(imgName), imgName)
                    ));
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
               } finally {
                    consumerExecutor.shutdown();
                    producerExecutor.shutdown();
                }
            });


            producerFutures.add(future);
        });

        //      Shut down producer executor
        producerExecutor.shutdown();

        try {
            //      Wait for producer completion
            for (Future<?> future : producerFutures) {
                future.get();
            }

            //      Add poison pills for consumers
            for (int i = 0; i < consumerCount; i++) {
                queue.put(Optional.empty());
            }

            //      Wait for consumer completion
            for (Future<?> future : consumerFutures) {
                future.get();
            }

            System.out.println("All processing completed!");
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        } catch (ExecutionException e) {
            throw new RuntimeException("A worker task failed", e.getCause());
        }














//        Implementation with manual Thread creation
//
//        List<Thread> consumers = new ArrayList<>();
//        List<Thread> producers = new ArrayList<>();
//
//        for (int i = 0; i < 4; i++) {
//            /*
//    1. Checks if there is an image in the queue
//    2. Takes an ImagePair from Factory.queue
//    3. Embeds the secretImg in the coverImg
//    4. Saves the image to "outputDir"
//    5. Goes to step 1
//*/
//            Thread consumer = new Thread(new Consumer(queue, outputDirectory));
//
//            consumers.add(consumer);
//            consumer.start();
//        }
//
//        sortedCoverImgNames.forEach((imgName) -> {
//            Thread producer = new Thread(new Producer(queue, coverImgMap.get(imgName), secretImgMap.get(imgName), imgName));
//
//            producers.add(producer);
//            producer.start();
//        });
//
//        try {
//            // 1. Wait for every producer to finish.
//            for (Thread producer : producers) {
//                producer.join();
//            }
//
//            // 2. Send one poison pill per consumer.
//            for (int i = 0; i < consumers.size(); i++) {
//                queue.put(Optional.empty());
//            }
//
//            // 3. Wait for every consumer to finish.
//            for (Thread consumer : consumers) {
//                consumer.join();
//            }
//
//            System.out.println("All processing completed!");
//
//        } catch (InterruptedException e) {
//            Thread.currentThread().interrupt();
//        }
    }

    /***
     * Iterates over all files from @sourceDirectory and picks up image ones - those with extensions png.
     * Extracts from them the embedded images and saves the in the @outputDirectory with the same name as
     * the corresponding image from the @sourceDirectory.
     *  @param sourceDirectory the source directory containing the embedded images
     * @param outputDirectory the output directory in which the extracted images are saved
     */
    @Override
    public void extractPNGImages(String sourceDirectory, String outputDirectory) {

    }
}
