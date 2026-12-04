
package com.weather;

import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.chart.LineChart;
import javafx.scene.chart.NumberAxis;
import javafx.scene.chart.XYChart;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import javafx.util.Duration;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.Random;

public class RealTimeDataVisualizer extends Application {

    private static final int MAX_POINTS = 20;

    private LineChart<Number, Number> chart;

    private XYChart.Series<Number, Number> temperatureSeries;
    private XYChart.Series<Number, Number> humiditySeries;

    private Timeline timeline;
    private final Random random = new Random();

    private int totalPoints = 5;

    private double temperatureSum = 132.5;
    private double humiditySum = 271.7;

    private double minTemperature = 23.0;
    private double maxTemperature = 33.6;

    private double minHumidity = 40.0;
    private double maxHumidity = 80.0;

    private boolean running = false;
    private boolean paused = true;
    private boolean failNextUpdate = false;

    private Label temperatureValue;
    private Label humidityValue;
    private Label averageTempValue;
    private Label averageHumidityValue;

    private Label totalValue;
    private Label minMaxValue;
    private Label lastUpdateValue;

    private Label statusLabel;
    private Label errorLabel;

    private Button startButton;
    private Button pauseButton;
    private Button stopButton;
    private Button errorButton;

    @Override
    public void start(Stage stage) {

        // HEADER
        Label heading = new Label(
                "REAL-TIME DATA MONITORING SYSTEM");

        heading.setStyle(
                "-fx-font-size: 24px;" +
                "-fx-font-weight: bold;" +
                "-fx-text-fill: #333333;"
        );

        Label subtitle = new Label(
                "Live Sensor Analytics and Visualization Dashboard");

        subtitle.setStyle(
                "-fx-font-size: 13px;" +
                "-fx-text-fill: #64748b;"
        );

        Label studentName = new Label("Name: M.VARSHA");

        Label registerNumber = new Label(
                "Register Number: 2117250020493");

        studentName.setStyle(
                "-fx-font-size: 12px;" +
                "-fx-font-weight: bold;"
        );

        registerNumber.setStyle(
                "-fx-font-size: 12px;" +
                "-fx-font-weight: bold;"
        );

        HBox studentDetails = new HBox(
                25, studentName, registerNumber);

        studentDetails.setAlignment(Pos.CENTER);

        VBox header = new VBox(
                5, heading, subtitle, studentDetails);

        header.setAlignment(Pos.CENTER);
        header.setPadding(new Insets(15));

        // DASHBOARD CARDS
        temperatureValue = new Label("33.57 °C");
        humidityValue = new Label("53.73 %");

        averageTempValue = new Label("26.31 °C");
        averageHumidityValue = new Label("54.32 %");

        totalValue = new Label("5");
        minMaxValue = new Label("23.0 / 33.6 °C");
        lastUpdateValue = new Label("00:32:38");

        GridPane metrics = new GridPane();

        metrics.setHgap(12);
        metrics.setVgap(12);
        metrics.setPadding(new Insets(10));

        metrics.add(createCard(
                "CURRENT TEMPERATURE",
                temperatureValue, "#2563EB"), 0, 0);

        metrics.add(createCard(
                "CURRENT HUMIDITY",
                humidityValue, "#D97706"), 1, 0);

        metrics.add(createCard(
                "AVERAGE TEMPERATURE",
                averageTempValue, "#0891B2"), 2, 0);

        metrics.add(createCard(
                "AVERAGE HUMIDITY",
                averageHumidityValue, "#7C3AED"), 3, 0);

        metrics.add(createCard(
                "TOTAL READINGS",
                totalValue, "#059669"), 0, 1);

        metrics.add(createCard(
                "TEMPERATURE MIN / MAX",
                minMaxValue, "#DC2626"), 1, 1);

        metrics.add(createCard(
                "LAST UPDATE",
                lastUpdateValue, "#475569"), 2, 1);

        // BUTTONS
        startButton = new Button("Start");
        pauseButton = new Button("Pause");
        stopButton = new Button("Stop");
        errorButton = new Button("Simulate Error");

        startButton.setPrefWidth(110);
        pauseButton.setPrefWidth(110);
        stopButton.setPrefWidth(110);
        errorButton.setPrefWidth(140);

        startButton.setOnAction(e -> startUpdates());
        pauseButton.setOnAction(e -> pauseUpdates());
        stopButton.setOnAction(e -> stopUpdates());
        errorButton.setOnAction(e -> simulateError());

        HBox controls = new HBox(
                15,
                startButton,
                pauseButton,
                stopButton,
                errorButton
        );

        controls.setAlignment(Pos.CENTER);
        controls.setPadding(new Insets(12));

        // STATUS
        statusLabel = new Label("Status: Paused");

        statusLabel.setStyle(
                "-fx-font-size: 15px;" +
                "-fx-font-weight: bold;"
        );

        errorLabel = new Label("No errors");

        errorLabel.setStyle(
                "-fx-text-fill: #DC2626;" +
                "-fx-font-size: 13px;"
        );

        VBox statusBox = new VBox(
                8, statusLabel, errorLabel);

        statusBox.setAlignment(Pos.CENTER);
        statusBox.setPadding(new Insets(5));

        // CHART AXES
        NumberAxis xAxis = new NumberAxis();

        xAxis.setLabel("Time (Seconds)");
        xAxis.setForceZeroInRange(false);

        NumberAxis yAxis = new NumberAxis(0, 70, 10);

        yAxis.setLabel("Sensor Values");

        // LINE CHART
        chart = new LineChart<>(xAxis, yAxis);

        chart.setTitle("Live Temperature and Humidity Trends");

        chart.setAnimated(false);
        chart.setCreateSymbols(true);
        chart.setLegendVisible(true);

        chart.setPrefHeight(450);

        temperatureSeries = new XYChart.Series<>();
        temperatureSeries.setName("Temperature");

        humiditySeries = new XYChart.Series<>();
        humiditySeries.setName("Humidity");

        chart.getData().addAll(
                temperatureSeries,
                humiditySeries
        );

        // INITIAL GRAPH DATA
        double[] temperatures = {
                26, 27, 23, 23, 34
        };

        double[] humidities = {
                40, 61, 56, 60, 54
        };

        for (int i = 0; i < 5; i++) {

            temperatureSeries.getData().add(
                    new XYChart.Data<>(
                            i + 1, temperatures[i]));

            humiditySeries.getData().add(
                    new XYChart.Data<>(
                            i + 1, humidities[i]));
        }

        // FOOTER
        Label footer = new Label(
                "M.VARSHA  |  Register Number: 2117250020493"
        );

        footer.setStyle(
                "-fx-font-size: 12px;" +
                "-fx-text-fill: #64748b;"
        );

        footer.setPadding(new Insets(12));

        // MAIN LAYOUT
        VBox topSection = new VBox(
                5,
                header,
                metrics,
                controls,
                statusBox
        );

        topSection.setAlignment(Pos.CENTER);

        BorderPane root = new BorderPane();

        root.setTop(topSection);
        root.setCenter(chart);
        root.setBottom(footer);

        root.setStyle("-fx-background-color: #F8FAFC;");

        BorderPane.setMargin(
                chart,
                new Insets(10, 20, 10, 20));

        // SCENE
        Scene scene = new Scene(root, 1100, 850);

        stage.setTitle(
                "Real-Time Data Visualization Dashboard");

        stage.setMinWidth(900);
        stage.setMinHeight(700);

        stage.setScene(scene);
        stage.show();

        updateButtons();
    }

    // CREATE DASHBOARD CARD
    private VBox createCard(
            String title,
            Label value,
            String color) {

        Label titleLabel = new Label(title);

        titleLabel.setStyle(
                "-fx-font-size: 11px;" +
                "-fx-font-weight: bold;" +
                "-fx-text-fill: #64748b;"
        );

        value.setStyle(
                "-fx-font-size: 21px;" +
                "-fx-font-weight: bold;" +
                "-fx-text-fill: " + color + ";"
        );

        VBox card = new VBox(
                10, titleLabel, value);

        card.setAlignment(Pos.CENTER_LEFT);
        card.setPadding(new Insets(15));

        card.setPrefWidth(200);
        card.setMinHeight(85);

        card.setStyle(
                "-fx-background-color: white;" +
                "-fx-background-radius: 10;" +
                "-fx-border-color: #E2E8F0;" +
                "-fx-border-radius: 10;"
        );

        return card;
    }

    // START
    private void startUpdates() {

        if (running) {
            return;
        }

        if (timeline == null) {

            timeline = new Timeline(
                    new KeyFrame(
                            Duration.seconds(1),
                            e -> updateChart()
                    )
            );

            timeline.setCycleCount(
                    Timeline.INDEFINITE);
        }

        timeline.play();

        running = true;
        paused = false;

        statusLabel.setText("Status: Running");
        errorLabel.setText("No errors");

        updateButtons();
    }

    // PAUSE
    private void pauseUpdates() {

        if (!running || timeline == null) {
            return;
        }

        timeline.pause();

        running = false;
        paused = true;

        statusLabel.setText("Status: Paused");

        updateButtons();
    }

    // STOP AND RESET
    private void stopUpdates() {

        if (timeline != null) {
            timeline.stop();
            timeline = null;
        }

        running = false;
        paused = false;

        totalPoints = 0;

        temperatureSum = 0;
        humiditySum = 0;

        minTemperature = Double.MAX_VALUE;
        maxTemperature = Double.MIN_VALUE;

        minHumidity = Double.MAX_VALUE;
        maxHumidity = Double.MIN_VALUE;

        failNextUpdate = false;

        temperatureSeries.getData().clear();
        humiditySeries.getData().clear();

        temperatureValue.setText("-- °C");
        humidityValue.setText("-- %");

        averageTempValue.setText("-- °C");
        averageHumidityValue.setText("-- %");

        totalValue.setText("0");
        minMaxValue.setText("--");
        lastUpdateValue.setText("--");

        statusLabel.setText("Status: Stopped");
        errorLabel.setText("No errors");

        updateButtons();
    }

    // SIMULATE ERROR
    private void simulateError() {

        failNextUpdate = true;

        errorLabel.setText(
                "Data source failure scheduled for next update.");
    }

    // UPDATE CHART
    private void updateChart() {

        try {

            if (failNextUpdate) {

                failNextUpdate = false;

                throw new Exception(
                        "Unable to retrieve data");
            }

            double temperature =
                    20 + random.nextDouble() * 15;

            double humidity =
                    40 + random.nextDouble() * 40;

            totalPoints++;

            temperatureSum += temperature;
            humiditySum += humidity;

            minTemperature = Math.min(
                    minTemperature, temperature);

            maxTemperature = Math.max(
                    maxTemperature, temperature);

            minHumidity = Math.min(
                    minHumidity, humidity);

            maxHumidity = Math.max(
                    maxHumidity, humidity);

            // ADD CHART POINTS
            temperatureSeries.getData().add(
                    new XYChart.Data<>(
                            totalPoints, temperature));

            humiditySeries.getData().add(
                    new XYChart.Data<>(
                            totalPoints, humidity));

            // KEEP 20 VISIBLE POINTS
            if (temperatureSeries.getData().size()
                    > MAX_POINTS) {

                temperatureSeries.getData().remove(0);
                humiditySeries.getData().remove(0);
            }

            // UPDATE CURRENT VALUES
            temperatureValue.setText(
                    String.format("%.2f °C", temperature));

            humidityValue.setText(
                    String.format("%.2f %%", humidity));

            // UPDATE AVERAGES
            averageTempValue.setText(
                    String.format("%.2f °C",
                            temperatureSum / totalPoints));

            averageHumidityValue.setText(
                    String.format("%.2f %%",
                            humiditySum / totalPoints));

            // UPDATE TOTAL
            totalValue.setText(
                    String.valueOf(totalPoints));

            // UPDATE MIN AND MAX
            minMaxValue.setText(
                    String.format("%.1f / %.1f °C",
                            minTemperature, maxTemperature));

            // UPDATE TIME
            lastUpdateValue.setText(
                    LocalTime.now().format(
                            DateTimeFormatter.ofPattern(
                                    "HH:mm:ss")));

            statusLabel.setText("Status: Running");
            errorLabel.setText("No errors");

        } catch (Exception ex) {

            errorLabel.setText(
                    "Error: " + ex.getMessage());

            statusLabel.setText(
                    "Status: Running (Data Error)");
        }
    }

    // BUTTON MANAGEMENT
    private void updateButtons() {

        startButton.setDisable(running);

        pauseButton.setDisable(!running);

        stopButton.setDisable(
                !running && !paused &&
                totalPoints == 0 && timeline == null);

        errorButton.setDisable(!running);
    }

    // CLOSE APPLICATION
    @Override
    public void stop() {

        if (timeline != null) {
            timeline.stop();
            timeline = null;
        }

        running = false;
        paused = false;
    }

    public static void main(String[] args) {

        launch(args);
    }
}
