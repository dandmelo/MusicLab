package br.com.musiclab.view;

import br.com.musiclab.model.Scale;
import br.com.musiclab.service.AudioService;

import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Font;
import javafx.scene.text.Text;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class KeyboardView extends Pane {

    private static final double DEFAULT_WIDTH = 910;
    private static final double DEFAULT_HEIGHT = 220;

    private static final int BASE_MIDI = 60;

    private static final String[] WHITE_NOTES = {
        "C", "D", "E", "F", "G", "A", "B"
    };

    private static final int[] WHITE_MIDI = {
        0, 2, 4, 5, 7, 9, 11
    };

    private static final int[] BLACK_MIDI = {
        1, 3, 6, 8, 10
    };

    private static final int[] BLACK_POSITION = {
        0, 1, 3, 4, 5
    };

    private static final Color WHITE_NORMAL = Color.WHITE;
    private static final Color BLACK_NORMAL = Color.BLACK;

    private static final Color WHITE_SCALE = Color.LIGHTGREEN;
    private static final Color BLACK_SCALE = Color.SEAGREEN;

    private static final Color TONIC_COLOR = Color.GOLD;
    private static final Color CHORD_COLOR = Color.ORANGE;
    private static final Color PRESSED_COLOR = Color.LIGHTBLUE;

    private final AudioService audioService;

    private final Map<Integer, Rectangle> keys = new HashMap<>();
    private final Map<Integer, Color> normalColors = new HashMap<>();
    private final Map<Integer, Text> whiteKeyLabels = new HashMap<>();

    private final Set<Integer> scaleNotes = new HashSet<>();
    private final Set<Integer> activeChordNotes = new HashSet<>();

    private int tonic = -1;

    public KeyboardView(AudioService audioService) {

        this.audioService = audioService;

        setPrefSize(DEFAULT_WIDTH, DEFAULT_HEIGHT);
        setMinSize(420, 130);
        setMaxSize(Double.MAX_VALUE, 260);

        createWhiteKeys();
        createBlackKeys();
    }

    private void createWhiteKeys() {

        for (int octave = 0; octave < 2; octave++) {

            for (int i = 0; i < WHITE_NOTES.length; i++) {

                int midiNote = BASE_MIDI
                    + (octave * 12)
                    + WHITE_MIDI[i];

                Rectangle key = new Rectangle();

                key.setArcWidth(5);
                key.setArcHeight(5);
                key.setFill(WHITE_NORMAL);
                key.setStroke(Color.GRAY);

                Text label = new Text(WHITE_NOTES[i]);

                label.setFont(Font.font("Arial", 13));
                label.setFill(Color.BLACK);
                label.setMouseTransparent(true);

                registerKey(midiNote, key, WHITE_NORMAL);

                whiteKeyLabels.put(midiNote, label);

                getChildren().addAll(key, label);
            }
        }
    }

    private void createBlackKeys() {

        for (int octave = 0; octave < 2; octave++) {

            for (int i = 0; i < BLACK_MIDI.length; i++) {

                int midiNote = BASE_MIDI
                    + (octave * 12)
                    + BLACK_MIDI[i];

                Rectangle key = new Rectangle();

                key.setArcWidth(5);
                key.setArcHeight(5);
                key.setFill(BLACK_NORMAL);
                key.setStroke(Color.DARKGRAY);

                registerKey(midiNote, key, BLACK_NORMAL);

                getChildren().add(key);
            }
        }
    }

    private void registerKey(
        int midiNote,
        Rectangle key,
        Color normalColor
    ) {

        keys.put(midiNote, key);
        normalColors.put(midiNote, normalColor);

        key.setOnMousePressed(event -> {

            key.setFill(PRESSED_COLOR);

            audioService.playNote(midiNote);
        });

        key.setOnMouseReleased(event -> {

            audioService.stopNote(midiNote);

            updateKeyColor(midiNote);
        });
    }

    @Override
    protected void layoutChildren() {

        double keyboardWidth = getWidth();
        double keyboardHeight = getHeight();

        if (keyboardWidth <= 0 || keyboardHeight <= 0) {
            return;
        }

        double whiteWidth = keyboardWidth / 14.0;
        double blackWidth = whiteWidth * 0.62;
        double blackHeight = keyboardHeight * 0.62;

        // White keys
        for (int octave = 0; octave < 2; octave++) {

            for (int i = 0; i < WHITE_NOTES.length; i++) {

                int midiNote = BASE_MIDI
                    + (octave * 12)
                    + WHITE_MIDI[i];

                double x = (octave * 7 + i) * whiteWidth;

                Rectangle key = keys.get(midiNote);

                key.setX(x);
                key.setY(0);
                key.setWidth(whiteWidth - 1.5);
                key.setHeight(keyboardHeight);

                Text label = whiteKeyLabels.get(midiNote);

                double labelWidth = label.getLayoutBounds().getWidth();

                label.setX(x + (whiteWidth - labelWidth) / 2);
                label.setY(keyboardHeight - 14);
            }
        }

        // Black keys
        for (int octave = 0; octave < 2; octave++) {

            for (int i = 0; i < BLACK_MIDI.length; i++) {

                int midiNote = BASE_MIDI
                    + (octave * 12)
                    + BLACK_MIDI[i];

                double x = (octave * 7 + BLACK_POSITION[i] + 1)
                    * whiteWidth - blackWidth / 2.0;

                Rectangle key = keys.get(midiNote);

                key.setX(x);
                key.setY(0);
                key.setWidth(blackWidth);
                key.setHeight(blackHeight);
            }
        }
    }

    public void highlightScale(Scale scale) {

        activeChordNotes.clear();
        scaleNotes.clear();

        for (int note : scale.getNotes()) {
            scaleNotes.add(note);
        }

        tonic = scale.getNotes().get(0);

        for (int midiNote : keys.keySet()) {
            updateKeyColor(midiNote);
        }
    }

    public void clearScale() {

        activeChordNotes.clear();
        scaleNotes.clear();

        tonic = -1;

        for (int midiNote : keys.keySet()) {
            updateKeyColor(midiNote);
        }
    }

    public void highlightChord(int[] midiNotes) {

        activeChordNotes.clear();

        for (int midiNote : midiNotes) {
            activeChordNotes.add(midiNote);
        }

        for (int midiNote : keys.keySet()) {
            updateKeyColor(midiNote);
        }
    }

    public void clearChordHighlight() {

        activeChordNotes.clear();

        for (int midiNote : keys.keySet()) {
            updateKeyColor(midiNote);
        }
    }

    private void updateKeyColor(int midiNote) {

        Rectangle key = keys.get(midiNote);

        if (key == null) {
            return;
        }

        int note = midiNote % 12;

        if (activeChordNotes.contains(midiNote)) {

            key.setFill(CHORD_COLOR);

        } else if (note == tonic) {

            key.setFill(TONIC_COLOR);

        } else if (scaleNotes.contains(note)) {

            Color scaleColor = normalColors.get(midiNote) == WHITE_NORMAL
                ? WHITE_SCALE
                : BLACK_SCALE;

            key.setFill(scaleColor);

        } else {

            key.setFill(normalColors.get(midiNote));
        }
    }
}
