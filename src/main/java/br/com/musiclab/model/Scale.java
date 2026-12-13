package br.com.musiclab.model;

import java.util.ArrayList;
import java.util.List;

public class Scale {

    public enum Type {
        MAJOR,
        NATURAL_MINOR,
        HARMONIC_MINOR,
        MELODIC_MINOR
    }

    private final String tonic;
    private final Type type;

    // Notas representadas por valores de semitons (0 a 11)
    private final List<Integer> notes;

    // Nomes das notas conforme a grafia musical da escala
    private final List<String> noteNames;

    // Intervalos em semitons
    private static final int[] MAJOR_INTERVALS = {
        2, 2, 1, 2, 2, 2, 1
    };

    private static final int[] NATURAL_MINOR_INTERVALS = {
        2, 1, 2, 2, 1, 2, 2
    };

    private static final int[] HARMONIC_MINOR_INTERVALS = {
        2, 1, 2, 2, 1, 3, 1
    };

    private static final int[] MELODIC_MINOR_INTERVALS = {
        2, 1, 2, 2, 2, 2, 1
    };

    // Letras musicais
    private static final String[] LETTERS = {
        "C", "D", "E", "F", "G", "A", "B"
    };

    // Valores naturais das notas
    private static final int[] NATURAL_NOTES = {
        0, 2, 4, 5, 7, 9, 11
    };

    public Scale(String tonic, Type type) {

        if (tonic == null || type == null) {
            throw new IllegalArgumentException(
                "Tônica e tipo da escala são obrigatórios."
            );
        }

        this.tonic = tonic;
        this.type = type;

        this.notes = calculateNotes();
        this.noteNames = calculateNoteNames();
    }

    // Calcula os valores em semitons
    private List<Integer> calculateNotes() {

        List<Integer> result = new ArrayList<>();

        int root = noteToSemitone(tonic);

        int[] intervals = switch (type) {
            case MAJOR -> MAJOR_INTERVALS;
            case NATURAL_MINOR -> NATURAL_MINOR_INTERVALS;
            case HARMONIC_MINOR -> HARMONIC_MINOR_INTERVALS;
            case MELODIC_MINOR -> MELODIC_MINOR_INTERVALS;
        };

        int currentNote = root;

        result.add(currentNote);

        for (int interval : intervals) {
            currentNote = (currentNote + interval) % 12;
            result.add(currentNote);
        }

        return result;
    }

    // Calcula a grafia musical das notas
    private List<String> calculateNoteNames() {

        List<String> result = new ArrayList<>();

        int tonicLetter = letterIndex(tonic);

        for (int degree = 0; degree < 8; degree++) {

            int letterPosition = (tonicLetter + degree) % 7;

            String letter = LETTERS[letterPosition];

            int targetPitch = notes.get(degree);
            int naturalPitch = NATURAL_NOTES[letterPosition];

            int accidental = (targetPitch - naturalPitch + 12) % 12;

            String symbol = switch (accidental) {
                case 0 -> "";
                case 1 -> "#";
                case 2 -> "##";
                case 10 -> "bb";
                case 11 -> "b";
                default -> throw new IllegalStateException(
                    "Não foi possível determinar a grafia da nota."
                );
            };

            result.add(letter + symbol);
        }

        return result;
    }

    // Identifica a letra principal da tônica
    private int letterIndex(String note) {

        String letter = note.substring(0, 1).toUpperCase();

        for (int i = 0; i < LETTERS.length; i++) {

            if (LETTERS[i].equals(letter)) {
                return i;
            }
        }

        throw new IllegalArgumentException(
            "Tônica inválida: " + note
        );
    }

    // Converte a nota em valor de semitons
    private int noteToSemitone(String note) {

        return switch (note) {
            case "C", "B#" -> 0;
            case "C#", "Db" -> 1;
            case "D" -> 2;
            case "D#", "Eb" -> 3;
            case "E", "Fb" -> 4;
            case "E#", "F" -> 5;
            case "F#", "Gb" -> 6;
            case "G" -> 7;
            case "G#", "Ab" -> 8;
            case "A" -> 9;
            case "A#", "Bb" -> 10;
            case "B", "Cb" -> 11;
            default -> throw new IllegalArgumentException(
                "Tônica inválida: " + note
            );
        };
    }

    public String getTonic() {
        return tonic;
    }

    public Type getType() {
        return type;
    }

    public List<Integer> getNotes() {
        return List.copyOf(notes);
    }

    public List<String> getNoteNames() {
        return List.copyOf(noteNames);
    }
}
