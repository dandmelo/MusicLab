package br.com.musiclab;

import br.com.musiclab.controller.ScaleController;
import br.com.musiclab.model.Scale;
import br.com.musiclab.service.AudioService;
import br.com.musiclab.view.KeyboardView;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.FlowPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.stage.Stage;

import javafx.scene.image.Image;

import java.util.List;

public class App extends Application {

    private AudioService audioService;
    private ScaleController scaleController;

    private boolean chordPlaying = false;
    private int[] activeChordNotes = new int[0];

    @Override
    public void start(Stage stage) {

        audioService = new AudioService();

      // Application title
        Label musicTitle = new Label("Music");
        musicTitle.setFont(Font.font("Arial", 34));
        musicTitle.setTextFill(Color.WHITE);

        Label labTitle = new Label("Lab");
        labTitle.setFont(Font.font("Arial", 34));
        labTitle.setTextFill(Color.web("#FFD700"));

        HBox title = new HBox(0, musicTitle, labTitle);
        title.setAlignment(Pos.CENTER);

        // Subtitle
        Label subtitle = new Label("Explore o Universo Musical");
        subtitle.setFont(Font.font("Arial", 12));
        subtitle.setTextFill(Color.LIGHTGRAY);

        VBox header = new VBox(6, title, subtitle);
        header.setAlignment(Pos.CENTER);
        header.setPadding(new Insets(18, 20, 12, 20));

        // Keyboard
        Label keyboardTitle = new Label("Teclado Virtual");
        keyboardTitle.setFont(Font.font("Arial", 20));
        keyboardTitle.setTextFill(Color.WHITE);

        KeyboardView keyboard = new KeyboardView(audioService);

        scaleController = new ScaleController(keyboard);

        // Tonic selector
        ComboBox<String> tonicSelector = new ComboBox<>();

        tonicSelector.getItems().addAll(
                "",
                "C (DÓ)",
                "C# (DÓ#)",
                "Db (RÉb)",
                "D (RÉ)",
                "D# (RÉ#)",
                "Eb (MIb)",
                "E (MI)",
                "F (FÁ)",
                "F# (FÁ#)",
                "Gb (SOLb)",
                "G (SOL)",
                "G# (SOL#)",
                "Ab (LÁb)",
                "A (LÁ)",
                "A# (LÁ#)",
                "Bb (SIb)",
                "B (SI)");

        tonicSelector.setValue("");
        tonicSelector.setPrefWidth(125);

        // Scale type selector
        ComboBox<String> typeSelector = new ComboBox<>();

        typeSelector.getItems().addAll(
                "Maior",
                "Menor Natural",
                "Menor Harmônica",
                "Menor Melódica"
        );

        typeSelector.setValue("Maior");
        typeSelector.setPrefWidth(170);

        // Selection controls
        Label tonicLabel = new Label("Tonalidade:");
        Label typeLabel = new Label("Tipo:");

        tonicLabel.setTextFill(Color.WHITE);
        typeLabel.setTextFill(Color.WHITE);

        FlowPane controls = new FlowPane(
                10,
                8,
                tonicLabel,
                tonicSelector,
                typeLabel,
                typeSelector);

        controls.setAlignment(Pos.CENTER);

        // Scale information
        Label notesTitle = new Label("Notas da Escala:");
        notesTitle.setTextFill(Color.WHITE);

        FlowPane notesDisplay = new FlowPane();
        notesDisplay.setHgap(12);
        notesDisplay.setVgap(6);
        notesDisplay.setAlignment(Pos.CENTER);

        VBox scaleInformation = new VBox(
                8,
                notesTitle,
                notesDisplay);

        scaleInformation.setAlignment(Pos.CENTER);

        // Chord information
        Label chordTitle = new Label("Acorde da Tônica:");
        chordTitle.setTextFill(Color.WHITE);

        FlowPane chordNotesDisplay = new FlowPane();
        chordNotesDisplay.setHgap(12);
        chordNotesDisplay.setVgap(6);
        chordNotesDisplay.setAlignment(Pos.CENTER);

        Label chordType = new Label();
        chordType.setTextFill(Color.LIGHTGRAY);
        chordType.setFont(Font.font("Arial", 12));

        VBox chordInformation = new VBox(
                8,
                chordTitle,
                chordNotesDisplay,
                chordType);

        chordInformation.setAlignment(Pos.CENTER);

        // Chord button
        Button playChordButton = new Button("♪♫  Tocar Acorde");

        playChordButton.setPrefWidth(155);
        playChordButton.setPrefHeight(40);
        playChordButton.setFont(Font.font("Arial", 14));
        playChordButton.setDisable(true);

        updateChordButtonStyle(playChordButton, false);

        // Audio status
        Label audioStatus = new Label(
                audioService.isAvailable()
                        ? "Áudio disponível"
                        : "Áudio indisponível neste dispositivo");

        audioStatus.setTextFill(
                audioService.isAvailable()
                        ? Color.LIGHTGREEN
                        : Color.SALMON);

        // Update scale and chord information
        Runnable updateScale = () -> {

            // Stop the previous chord before changing scale
            stopChord(keyboard, playChordButton);

            String selectedTonic = tonicSelector.getValue();

            if (selectedTonic == null || selectedTonic.isBlank()) {

                scaleController.clearScale();

                notesDisplay.getChildren().clear();
                chordNotesDisplay.getChildren().clear();

                chordType.setText("");

                scaleInformation.setVisible(false);
                scaleInformation.setManaged(false);

                chordInformation.setVisible(false);
                chordInformation.setManaged(false);

                playChordButton.setVisible(false);
                playChordButton.setManaged(false);
                playChordButton.setDisable(true);

                return;
            }

            // Extract the musical notation
            String tonic = selectedTonic;

            if (tonic.contains(" (")) {
                tonic = tonic.substring(0, tonic.indexOf(" ("));
            }

            // Determine scale type
            Scale.Type scaleType = switch (typeSelector.getValue()) {
                case "Maior" -> Scale.Type.MAJOR;
                case "Menor Natural" -> Scale.Type.NATURAL_MINOR;
                case "Menor Harmônica" -> Scale.Type.HARMONIC_MINOR;
                case "Menor Melódica" -> Scale.Type.MELODIC_MINOR;
                default -> throw new IllegalArgumentException(
                    "Tipo de escala inválido."
                );
            };

            // Calculate selected scale
            scaleController.selectScale(tonic, scaleType);

            Scale currentScale = scaleController.getCurrentScale();

            // Display scale notes
            List<String> notes = currentScale.getNoteNames();

            notesDisplay.getChildren().clear();

            for (int i = 0; i < 7; i++) {

                String note = notes.get(i);

                Label noteName = new Label(note);
                noteName.setFont(Font.font("Arial", 17));
                noteName.setTextFill(Color.LIGHTGREEN);

                Label pronunciation = new Label(
                        getNotePronunciation(note));

                pronunciation.setFont(Font.font("Arial", 11));
                pronunciation.setTextFill(Color.LIGHTGRAY);

                VBox noteColumn = new VBox(
                        2,
                        noteName,
                        pronunciation);

                noteColumn.setAlignment(Pos.CENTER);

                notesDisplay.getChildren().add(noteColumn);
            }

            // Display tonic chord
            List<String> chordNotes = scaleController.getTonicChordNoteNames();

            chordNotesDisplay.getChildren().clear();

            for (String note : chordNotes) {

                Label noteName = new Label(note);
                noteName.setFont(Font.font("Arial", 17));
                noteName.setTextFill(Color.GOLD);

                Label pronunciation = new Label(
                        getNotePronunciation(note));

                pronunciation.setFont(Font.font("Arial", 11));
                pronunciation.setTextFill(Color.LIGHTGRAY);

                VBox noteColumn = new VBox(
                        2,
                        noteName,
                        pronunciation);

                noteColumn.setAlignment(Pos.CENTER);

                chordNotesDisplay.getChildren().add(noteColumn);
            }

            // Display chord classification
            chordType.setText(
                    scaleType == Scale.Type.MAJOR
                            ? "Tríade Maior"
                            : "Tríade Menor");

            // Show scale and chord information
            scaleInformation.setVisible(true);
            scaleInformation.setManaged(true);

            chordInformation.setVisible(true);
            chordInformation.setManaged(true);

            playChordButton.setVisible(true);
            playChordButton.setManaged(true);
            playChordButton.setDisable(!audioService.isAvailable());
        };

        // Button toggle behavior
        playChordButton.setOnAction(event -> {

            if (chordPlaying) {

                stopChord(keyboard, playChordButton);

            } else {

                activeChordNotes = scaleController.getTonicChordMidiNotes();

                if (activeChordNotes.length == 0
                        || !audioService.isAvailable()) {
                    return;
                }

                audioService.playChord(activeChordNotes);

                keyboard.highlightChord(activeChordNotes);

                chordPlaying = true;

                updateChordButtonStyle(playChordButton, true);
            }
        });

        // Selection events
        tonicSelector.setOnAction(event -> updateScale.run());
        typeSelector.setOnAction(event -> updateScale.run());

        // Initialize interface
        updateScale.run();

        // Main content
        VBox content = new VBox(
                14,
                keyboardTitle,
                controls,
                keyboard,
                scaleInformation,
                chordInformation,
                playChordButton,
                audioStatus);

        content.setAlignment(Pos.CENTER);
        content.setPadding(new Insets(12, 20, 20, 20));
        content.setFillWidth(true);

        // Main layout
        BorderPane layout = new BorderPane();

        layout.setTop(header);
        layout.setCenter(content);
        layout.setStyle("-fx-background-color: #171717;");

        // Scene
        Scene scene = new Scene(layout, 1100, 700);

        stage.setTitle("MusicLab");
        stage.setScene(scene);

        stage.setMinWidth(760);
        stage.setMinHeight(600);

        stage.setOnCloseRequest(event -> {

            stopChord(keyboard, playChordButton);

            audioService.close();
        });

        Image appIcon = new Image(
            getClass().getResourceAsStream("/images/musiclab-icon.png")
        );

        stage.getIcons().add(appIcon);

        stage.show();
    }

    private void stopChord(
            KeyboardView keyboard,
            Button button) {

        if (!chordPlaying) {
            return;
        }

        audioService.stopChord(activeChordNotes);

        keyboard.clearChordHighlight();

        chordPlaying = false;
        activeChordNotes = new int[0];

        updateChordButtonStyle(button, false);
    }

    private void updateChordButtonStyle(
            Button button,
            boolean playing) {

        if (playing) {

            button.setText("♪♫  Parar Acorde");

            button.setStyle(
                    "-fx-background-color: #A65D18;" +
                            "-fx-text-fill: white;" +
                            "-fx-font-size: 14px;" +
                            "-fx-background-radius: 6px;");

        } else {

            button.setText("♪♫  Tocar Acorde");

            button.setStyle(
                    "-fx-background-color: #2E8B57;" +
                            "-fx-text-fill: white;" +
                            "-fx-font-size: 14px;" +
                            "-fx-background-radius: 6px;");
        }
    }

    private String getNotePronunciation(String note) {

        String letter = note.substring(0, 1);

        String pronunciation = switch (letter) {

            case "C" -> "DÓ";
            case "D" -> "RÉ";
            case "E" -> "MI";
            case "F" -> "FÁ";
            case "G" -> "SOL";
            case "A" -> "LÁ";
            case "B" -> "SI";

            default -> "";
        };

        return pronunciation + note.substring(1);
    }

    public static void main(String[] args) {
        launch(args);
    }
}
