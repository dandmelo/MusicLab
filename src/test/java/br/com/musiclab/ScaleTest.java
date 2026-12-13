package br.com.musiclab;

import br.com.musiclab.model.Scale;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class ScaleTest {

    @Test
    void shouldCalculateCMajorScale() {

        Scale scale = new Scale("C", Scale.Type.MAJOR);

        List<Integer> expected = List.of(
            0, 2, 4, 5, 7, 9, 11, 0
        );

        assertEquals(expected, scale.getNotes());
    }

    @Test
    void shouldCalculateGMajorScale() {

        Scale scale = new Scale("G", Scale.Type.MAJOR);

        List<Integer> expected = List.of(
            7, 9, 11, 0, 2, 4, 6, 7
        );

        assertEquals(expected, scale.getNotes());
    }

    @Test
    void shouldCalculateANaturalMinorScale() {

        Scale scale = new Scale("A", Scale.Type.NATURAL_MINOR);

        List<Integer> expected = List.of(
            9, 11, 0, 2, 4, 5, 7, 9
        );

        assertEquals(expected, scale.getNotes());
    }

    @Test
    void shouldCalculateAHarmonicMinorScale() {

        Scale scale = new Scale("A", Scale.Type.HARMONIC_MINOR);

        List<Integer> expected = List.of(
            9, 11, 0, 2, 4, 5, 8, 9
        );

        assertEquals(expected, scale.getNotes());
    }

    @Test
    void shouldCalculateAMelodicMinorScale() {

        Scale scale = new Scale("A", Scale.Type.MELODIC_MINOR);

        List<Integer> expected = List.of(
            9, 11, 0, 2, 4, 6, 8, 9
        );

        assertEquals(expected, scale.getNotes());
    }

    @Test
    void shouldRejectInvalidTonic() {

        assertThrows(
            IllegalArgumentException.class,
            () -> new Scale("H", Scale.Type.MAJOR)
        );
    }

    @Test
    void shouldRejectNullTonic() {

        assertThrows(
            IllegalArgumentException.class,
            () -> new Scale(null, Scale.Type.MAJOR)
        );
    }

    @Test
    void shouldRejectNullScaleType() {

        assertThrows(
            IllegalArgumentException.class,
            () -> new Scale("C", null)
        );
    }

    @Test
    void shouldSpellDbMajorScaleCorrectly() {

        Scale scale = new Scale("Db", Scale.Type.MAJOR);

        List<String> expected = List.of(
            "Db", "Eb", "F", "Gb",
            "Ab", "Bb", "C", "Db"
        );

        assertEquals(expected, scale.getNoteNames());
    }

    @Test
    void shouldSpellCSharpMajorScaleCorrectly() {

        Scale scale = new Scale("C#", Scale.Type.MAJOR);

        List<String> expected = List.of(
            "C#", "D#", "E#", "F#",
            "G#", "A#", "B#", "C#"
        );

        assertEquals(expected, scale.getNoteNames());
    }
}
