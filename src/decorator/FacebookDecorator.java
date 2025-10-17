package decorator;

public class FacebookDecorator extends NotifierDecorator {

    public FacebookDecorator(Notifier notifier) {
        super(notifier);
    }

    @Override
    public void send(String message) {
        super.send(message);
        System.out.println("Also sending FACEBOOK message: " + message);
    }
}
