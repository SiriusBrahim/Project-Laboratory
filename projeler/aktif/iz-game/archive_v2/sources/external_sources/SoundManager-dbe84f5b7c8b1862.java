package com.iz.labirent;

import android.content.Context;
import android.media.AudioManager;
import android.media.ToneGenerator;

/**
 * Simple sound manager handling short tone feedback used throughout the game.
 * Uses Android {@link ToneGenerator} for portability – no external sound assets are required.
 */
public class SoundManager {
    // Tone identifiers used by IzGameView
    public static final int TONE_ACK = 1;      // Step / Footstep
    public static final int TONE_PROMPT = 2;   // Generic prompt
    public static final int TONE_ALERT = 3;    // Distortion / Warning
    public static final int TONE_BEEP2 = 4;    // Turn feedback
    public static final int TONE_BREAK = 5;    // UI Negative / Error
    public static final int TONE_SUCCESS = 6;  // Level complete
    public static final int TONE_DOOR = 7;     // Door opening
    public static final int TONE_MENU = 8;     // Menu hover
    public static final int TONE_START = 9;    // Level start

    private final AudioManager audioManager;
    private final ToneGenerator toneGen;
    private int volume = 80;

    public SoundManager(Context context) {
        audioManager = (AudioManager) context.getApplicationContext().getSystemService(Context.AUDIO_SERVICE);
        toneGen = new ToneGenerator(AudioManager.STREAM_MUSIC, ToneGenerator.MAX_VOLUME);
    }

    public void setVolume(float volume) {
        int next = Math.max(0, Math.min(100, Math.round(volume * 100f)));
        if (next == this.volume) return;
        this.volume = next;
    }

    public void playTone(int tone, int ms) {
        if (volume <= 0) return;
        if (audioManager != null && audioManager.getStreamVolume(AudioManager.STREAM_MUSIC) <= 0) return;
        int duration = Math.max(30, Math.min(ms, 500));
        int toneType;
        switch (tone) {
            case TONE_ACK:
                toneType = ToneGenerator.TONE_PROP_ACK;
                break;
            case TONE_PROMPT:
                toneType = ToneGenerator.TONE_PROP_BEEP;
                break;
            case TONE_ALERT:
                toneType = ToneGenerator.TONE_PROP_BEEP2;
                break;
            case TONE_BEEP2:
                toneType = ToneGenerator.TONE_CDMA_PIP;
                break;
            case TONE_BREAK:
                toneType = ToneGenerator.TONE_PROP_NACK;
                break;
            case TONE_SUCCESS:
                toneType = ToneGenerator.TONE_DTMF_D;
                break;
            case TONE_DOOR:
                toneType = ToneGenerator.TONE_CDMA_ALERT_CALL_GUARD;
                break;
            case TONE_MENU:
                toneType = ToneGenerator.TONE_CDMA_SOFT_ERROR_LITE;
                break;
            case TONE_START:
                toneType = ToneGenerator.TONE_CDMA_CONFIRM;
                break;
            default:
                toneType = ToneGenerator.TONE_PROP_ACK;
        }
        toneGen.startTone(toneType, duration);
    }
}
