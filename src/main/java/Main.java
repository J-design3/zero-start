import zero.ui.Label;
import zero.App;

public class Main extends App {
        @Override public void settings() {
        title("Greeting");
        size(420, 240);
        padding(20);
    }


    public void setup() {
        var greeting = new Label("Hello, naomi!");
        show(greeting);
    }
    public static void main(String[] args) { launch(args); }
}
