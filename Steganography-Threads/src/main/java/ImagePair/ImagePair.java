package ImagePair;

import java.awt.image.BufferedImage;

/**
 * Record containing the pair of a cover image and the secret image that will be embedded into it. ImagePairs are created only if the corresponding cover-secret images are compatible.
 *
 * @param coverImg the cover image
 * @param secretImg the secret image that will be embedded into the cover one
 */
public record ImagePair(BufferedImage coverImg, BufferedImage secretImg, String imgName) {}