package facade;

public class BitrateReader {
    public static VideoFile read(VideoFile file, Codec codec) {
        System.out.println("BitrateReader: reading file...");
        return file;
    }

    public static VideoFile convert(VideoFile buffer, Codec codec) {
        System.out.println("BitrateReader: writing file with " + ((codec instanceof MPEG4Codec) ? "mp4" : "ogg") + " codec...");
        return buffer;
    }
}
