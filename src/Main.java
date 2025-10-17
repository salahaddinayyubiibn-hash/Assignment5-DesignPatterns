import decorator.*;
import facade.*;

public class Main {
    public static void main(String[] args) {
        // === Decorator Test ===
        Notifier email = new EmailNotifier();
        Notifier sms = new SMSDecorator(email);
        Notifier facebook = new FacebookDecorator(sms);
        facebook.send("Assignment 5 is ready!");

        System.out.println("\n=== Facade Test ===");
        VideoConversionFacade converter = new VideoConversionFacade();
        AudioMixer.File result = converter.convertVideo("youtubevideo.ogg", "mp4");
        System.out.println("Converted file: " + result.getFilename());
    }
}
