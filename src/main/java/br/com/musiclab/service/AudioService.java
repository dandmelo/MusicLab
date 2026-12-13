package br.com.musiclab.service;

import javax.sound.midi.MidiChannel;
import javax.sound.midi.MidiSystem;
import javax.sound.midi.MidiUnavailableException;
import javax.sound.midi.Synthesizer;

public class AudioService implements AutoCloseable {

    private Synthesizer synthesizer;
    private MidiChannel channel;

    public AudioService() {
        initializeSynthesizer();
    }

    private void initializeSynthesizer() {

        try {

            synthesizer = MidiSystem.getSynthesizer();
            synthesizer.open();

            MidiChannel[] channels = synthesizer.getChannels();

            if (channels.length > 0) {
                channel = channels[0];
                channel.programChange(0);
            }

        } catch (MidiUnavailableException e) {

            System.err.println(
                "Não foi possível inicializar o áudio: "
                + e.getMessage()
            );
        }
    }

    public boolean isAvailable() {
        return channel != null;
    }

    public void playNote(int midiNote) {

        if (isAvailable()) {
            channel.noteOn(midiNote, 90);
        }
    }

    public void stopNote(int midiNote) {

        if (isAvailable()) {
            channel.noteOff(midiNote);
        }
    }

    public void playChord(int[] midiNotes) {

        if (!isAvailable()) {
            return;
        }

        for (int midiNote : midiNotes) {
            channel.noteOn(midiNote, 90);
        }
    }

    public void stopChord(int[] midiNotes) {

        if (!isAvailable()) {
            return;
        }

        for (int midiNote : midiNotes) {
            channel.noteOff(midiNote);
        }
    }

    @Override
    public void close() {

        if (synthesizer != null && synthesizer.isOpen()) {
            synthesizer.close();
        }
    }
}
