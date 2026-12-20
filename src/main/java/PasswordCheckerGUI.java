import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class PasswordCheckerGUI extends Application {

    @Override
    public void start(Stage stage) {

        // Title
        Label title = new Label("🔐 Password Strength Checker");
        title.setStyle("-fx-font-size: 18px; -fx-font-weight: bold;");

        // Password field
        PasswordField passwordField = new PasswordField();
        passwordField.setPromptText("Enter your password");
        passwordField.setPrefWidth(260);

        // Progress bar
        ProgressBar progressBar = new ProgressBar(0);
        progressBar.setPrefWidth(260);

        // Result label
        Label strengthLabel = new Label();
        strengthLabel.setWrapText(true);

        // Button (NO text blocks – safe)
        Button checkBtn = new Button("Check Strength");
        checkBtn.setPrefWidth(260);
        checkBtn.setStyle(
                "-fx-background-color: #5B86E5;" +
                        "-fx-text-fill: white;" +
                        "-fx-font-weight: bold;"
        );

        checkBtn.setOnAction(e ->
                updateStrength(passwordField.getText(), strengthLabel, progressBar)
        );

        // Card panel
        VBox card = new VBox(12);
        card.getStyleClass().add("card");
        card.setAlignment(Pos.CENTER);
        card.getChildren().addAll(
                title,
                passwordField,
                progressBar,
                checkBtn,
                strengthLabel
        );

        // Root background
        VBox root = new VBox();
        root.setId("root");
        root.setAlignment(Pos.CENTER);
        root.setPadding(new Insets(20));
        root.getChildren().add(card);

        // Scene
        Scene scene = new Scene(root, 420, 320);
        scene.getStylesheets().add(
                getClass().getResource("/style.css").toExternalForm()
        );

        stage.setTitle("Password Checker");
        stage.setScene(scene);
        stage.show();
    }

    // Password strength logic
    private void updateStrength(String password, Label label, ProgressBar bar) {

        int score = 0;
        StringBuilder feedback = new StringBuilder("Missing: ");

        boolean hasLength = password.length() >= 8;
        boolean hasUpper = password.matches(".*[A-Z].*");
        boolean hasLower = password.matches(".*[a-z].*");
        boolean hasNumber = password.matches(".*[0-9].*");
        boolean hasSpecial = password.matches(".*[@#$%!].*");

        if (hasLength) score++; else feedback.append("8+ chars, ");
        if (hasUpper) score++; else feedback.append("uppercase, ");
        if (hasLower) score++; else feedback.append("lowercase, ");
        if (hasNumber) score++; else feedback.append("number, ");
        if (hasSpecial) score++; else feedback.append("special char, ");

        bar.setProgress(score / 5.0);

        if (score <= 2) {
            label.setText("❌ Weak Password\n" + feedback);
            label.setStyle("-fx-text-fill: red; -fx-font-weight: bold;");
        }
        else if (score <= 4) {
            label.setText("⚠️ Medium Password\n" + feedback);
            label.setStyle("-fx-text-fill: orange; -fx-font-weight: bold;");
        }
        else {
            label.setText("✅ Strong Password\nAll security requirements satisfied.");
            label.setStyle("-fx-text-fill: green; -fx-font-weight: bold;");
        }
    }

    public static void main(String[] args) {
        launch();
    }
}
