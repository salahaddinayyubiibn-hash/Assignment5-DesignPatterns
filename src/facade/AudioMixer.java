package facade;

public class AudioMixer {
    public File mix(VideoFile result) {
        System.out.println("AudioMixer: fixing audio...");
        return new File(result.getName());
    }

    public static class File {
        private String filename;
        public File(String filename) {
            this.filename = filename;
        }

        public String getFilename() {
            return filename;
        }
    }
}
