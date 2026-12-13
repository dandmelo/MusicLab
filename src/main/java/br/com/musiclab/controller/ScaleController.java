package br.com.musiclab.controller;

import br.com.musiclab.model.Scale;
import br.com.musiclab.view.KeyboardView;

import java.util.List;

public class ScaleController {

    private final KeyboardView keyboardView;
    private Scale currentScale;

    public ScaleController(KeyboardView keyboardView) {
        this.keyboardView = keyboardView;
    }

    public void selectScale(String tonic, Scale.Type type) {

        currentScale = new Scale(tonic, type);

        keyboardView.highlightScale(currentScale);
    }

    public void clearScale() {

        currentScale = null;

        keyboardView.clearScale();
    }

    public Scale getCurrentScale() {
        return currentScale;
    }

    public List<String> getTonicChordNoteNames() {

        if (currentScale == null) {
            return List.of();
        }

        List<String> notes = currentScale.getNoteNames();

        return List.of(
            notes.get(0),
            notes.get(2),
            notes.get(4)
        );
    }

    public int[] getTonicChordMidiNotes() {

        if (currentScale == null) {
            return new int[0];
        }

        List<Integer> notes = currentScale.getNotes();

        int[] chordNotes = new int[3];

        int previousMidiNote = -1;

        int[] degrees = {0, 2, 4};

        for (int i = 0; i < degrees.length; i++) {

            int midiNote = 60 + notes.get(degrees[i]);

            while (midiNote <= previousMidiNote) {
                midiNote += 12;
            }

            chordNotes[i] = midiNote;
            previousMidiNote = midiNote;
        }

        return chordNotes;
    }
}
