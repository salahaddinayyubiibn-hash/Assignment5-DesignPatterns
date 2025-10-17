package facade;

public class CodecFactory {
    public static Codec extract(VideoFile file) {
        System.out.println("CodecFactory: extracting " + file.getCodecType() + " codec...");
        if (file.getCodecType().equals("mp4")) {
            return new MPEG4Codec();
        } else {
            return new OggCodec();
        }
    }
}
