package ImageCodec;

public class ImageCodecImpl implements ImageCodec{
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
        /*
         * Suzdavat se 5 Producer-a i 5 Consumer-a za nachalo. Moje da se vidi kolko available threads ima, i pri nalichie na nad 5 img file-a da se suzdadat po oshte edin pair Producer - Consumer za vseki img nad 5. Tuk zapazvam vseki file ot secretSourceDir i coverSourceDir, koito e s extension .png v suotvetstvashtite secretImageList i coverImageList. Trqbva listovete da sa statichni i promenlivi. Sortiram gi leksikografski.
         */



        /* Opisanieto dolu e kakvo trqbva vseki Producer thread da pravi:
         *   Za vseki secretImg tursi podobavasht (spored iziskvaniqta za razmer) coverImg ot coverSourceDir. Kogato nameri, pravi ImagePair za 2te i vika Factory.queue.put(imagePair), sled koeto trie. Tova pulni BlockingQueue-to. Tova vsichkoto trqbva da se sluchi v syncronized method vuv Factory, primerno Factory.read(). Ideqta e da moje samo po edin thread da vzima secretImg, da go slaga sus suotvetstvasht coverImg v imagePair i da trie 2te snimki ot coverImagesList i secretImagesList. Sled tva pulni queueto.
         *
         * Opisanieto dolu e kakvo trqbva vseki Consumer thread da pravi:
         *   Suzdadenite Consumer threads spinkat dokato chakat BlockingQueue da se napulni. Shtom tova stane, te udrqt edno Factory.queue.take(); i vzimat edin imagePair. Shtom go vzemat, izpolzvat steganografskata logika za kriene na secretImg v coverImg i zapazvat rezultata v outputDirectory.
         * */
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
