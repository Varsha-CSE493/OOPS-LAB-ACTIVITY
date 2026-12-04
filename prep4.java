
package exp14;

import java.io.File;

import javafx.application.Application;
import javafx.stage.Stage;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.control.Button;
import javafx.scene.control.Slider;
import javafx.scene.layout.VBox;
import javafx.scene.layout.HBox;
import javafx.geometry.Pos;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
import javafx.util.Duration;

public class prep4 extends Application {

    private MediaPlayer player;
    private String currentSource;

    private Label statusLabel;
    private Label timeLabel;
    private Slider progressSlider;

    private Button playButton;
    private Button pauseButton;
    private Button stopButton;

    private boolean isSeeking = false;

    @Override
    public void start(Stage stage) {

        // Heading
        Label heading = new Label("JavaFX Media Player");
        heading.setStyle(
            "-fx-font-size: 24px; -fx-font-weight: bold;"
        );

        
        Label nameLabel = new Label("Name: M.Varsha");
        Label registerLabel = new Label(
            "Register Number: 2117250020493"
        );

        nameLabel.setStyle(
            "-fx-font-size: 14px; -fx-font-weight: bold;"
        );

        registerLabel.setStyle(
            "-fx-font-size: 14px; -fx-font-weight: bold;"
        );

     
        Label inputLabel = new Label(
            "Enter Audio URL or File Path:"
        );

        TextField urlField = new TextField();
        urlField.setPromptText(
            "Enter audio URL or file path"
        );
        urlField.setPrefWidth(350);

   
        playButton = new Button("Play");
        pauseButton = new Button("Pause");
        stopButton = new Button("Stop");

        pauseButton.setDisable(true);
        stopButton.setDisable(true);

 
        statusLabel = new Label("Status: STOPPED");


        progressSlider = new Slider(0, 100, 0);
        progressSlider.setPrefWidth(350);
        progressSlider.setDisable(true);

 
        timeLabel = new Label("00:00 / 00:00");

        playButton.setOnAction(e -> {

            String source = urlField.getText().trim();

            if (source.isEmpty()) {
                statusLabel.setText(
                    "Status: Enter an audio file!"
                );
                return;
            }

            if (player == null || !source.equals(currentSource)) {
                loadMedia(source);
                return;
            }

            if (player.getStatus() == MediaPlayer.Status.PAUSED
                    || player.getStatus() == MediaPlayer.Status.READY
                    || player.getStatus() == MediaPlayer.Status.STOPPED) {

                player.play();
            }
        });

    
        pauseButton.setOnAction(e -> {

            if (player != null &&
                    player.getStatus() == MediaPlayer.Status.PLAYING) {

                player.pause();
            }
        });

 
        stopButton.setOnAction(e -> {

            if (player != null) {

                player.stop();
                player.seek(Duration.ZERO);

                statusLabel.setText("Status: STOPPED");

                progressSlider.setValue(0);

                timeLabel.setText(
                    "00:00 / " + formatTime(player.getTotalDuration())
                );

                pauseButton.setDisable(true);
                stopButton.setDisable(true);
            }
        });

        
        progressSlider.setOnMousePressed(e -> {
            isSeeking = true;
        });

        
        progressSlider.setOnMouseReleased(e -> {

            if (player != null) {

                double seconds = progressSlider.getValue();

                player.seek(Duration.seconds(seconds));
            }

            isSeeking = false;
        });

   
        HBox buttonBox = new HBox(
            15,
            playButton,
            pauseButton,
            stopButton
        );

        buttonBox.setAlignment(Pos.CENTER);

        VBox studentBox = new VBox(
            5,
            nameLabel,
            registerLabel
        );

        studentBox.setAlignment(Pos.CENTER);

        VBox root = new VBox(
            12,
            heading,
            studentBox,
            inputLabel,
            urlField,
            buttonBox,
            statusLabel,
            progressSlider,
            timeLabel
        );

        root.setAlignment(Pos.CENTER);
        root.setStyle("-fx-padding: 25;");

        
        Scene scene = new Scene(root, 500, 450);

        stage.setTitle("JavaFX Media Player - M.Varsha");
        stage.setScene(scene);
        stage.show();
    }

  
    private void loadMedia(String source) {

        try {

            
            if (player != null) {

                player.stop();
                player.dispose();
                player = null;
            }

            Media media;

            
            if (source.startsWith("http://")
                    || source.startsWith("https://")) {

                media = new Media(source);

            } else {

                File file = new File(
                    source.replace("\"", "")
                );

                if (!file.exists() || !file.isFile()) {

                    statusLabel.setText(
                        "Status: ERROR - Unable to load media file."
                    );

                    return;
                }

                media = new Media(file.toURI().toString());
            }

           
            MediaPlayer newPlayer = new MediaPlayer(media);

            player = newPlayer;
            currentSource = source;

            statusLabel.setText("Status: LOADING...");

            progressSlider.setDisable(true);
            progressSlider.setValue(0);

            pauseButton.setDisable(true);
            stopButton.setDisable(true);

        
            newPlayer.setOnReady(() -> {

                statusLabel.setText("Status: READY");

                Duration total = newPlayer.getTotalDuration();

                progressSlider.setMax(total.toSeconds());
                progressSlider.setValue(0);
                progressSlider.setDisable(false);

                timeLabel.setText(
                    "00:00 / " + formatTime(total)
                );

                newPlayer.play();
            });

       
            newPlayer.setOnPlaying(() -> {

                statusLabel.setText("Status: PLAYING");

                pauseButton.setDisable(false);
                stopButton.setDisable(false);
            });

        
            newPlayer.setOnPaused(() -> {

                statusLabel.setText("Status: PAUSED");
            });

         
            newPlayer.setOnStopped(() -> {

                statusLabel.setText("Status: STOPPED");
            });

            
            newPlayer.setOnEndOfMedia(() -> {

                statusLabel.setText("Status: FINISHED");

                progressSlider.setValue(
                    progressSlider.getMax()
                );

                pauseButton.setDisable(true);
                stopButton.setDisable(true);
            });

            newPlayer.currentTimeProperty().addListener(
                (observable, oldTime, newTime) -> {

                    if (!isSeeking) {

                        progressSlider.setValue(
                            newTime.toSeconds()
                        );
                    }

                    timeLabel.setText(
                        formatTime(newTime) + " / "
                        + formatTime(newPlayer.getTotalDuration())
                    );
                }
            );

            newPlayer.setOnError(() -> {

                statusLabel.setText(
                    "Status: ERROR - Unable to load media file."
                );

                pauseButton.setDisable(true);
                stopButton.setDisable(true);

                System.out.println(newPlayer.getError());
            });

        } catch (Exception ex) {

            statusLabel.setText(
                "Status: ERROR - Unable to load media file."
            );

            ex.printStackTrace();
        }
    }

   
    private String formatTime(Duration duration) {

        if (duration == null || duration.isUnknown()
                || duration.isIndefinite()) {

            return "00:00";
        }

        int totalSeconds = (int) duration.toSeconds();

        int minutes = totalSeconds / 60;
        int seconds = totalSeconds % 60;

        return String.format(
            "%02d:%02d",
            minutes,
            seconds
        );
    }

    @Override
    public void stop() {

        if (player != null) {

            player.stop();
            player.dispose();
        }
    }

    public static void main(String[] args) {

        launch(args);
    }
}
