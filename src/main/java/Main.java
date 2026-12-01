import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;

public class Main extends Application {

    @Override
    public void start(Stage stage) {
        Label label = new Label("Hello, World!");
        Scene scene = new Scene(new StackPane(label), 400, 300);

        stage.setTitle("Hello JavaFX");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}


// import agent.ConsumerAgent;
//
// public class Main {
//     public static void main(String[] args) {
//         ConsumerAgent buyerAgent = new ConsumerAgent();
//         System.out.println("AID: " + buyerAgent.getAID());
//     }
// }
