import ImageCodec.ImageCodecImpl;

public class Main {
    public static void main(String[] args) {
        ImageCodecImpl imgCodec = new ImageCodecImpl();

        imgCodec.embedPNGImages("C:\\Users\\mrvik\\Pictures\\phone-Others\\Download", "C:\\Users\\mrvik\\Pictures\\phone-Others\\Download", "C:\\Users\\mrvik\\Desktop\\results");
    }
}

