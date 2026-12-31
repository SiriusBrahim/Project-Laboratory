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
    public static final int TONE_ACK = 1;      // acknowledgement / click
    public static final int TONE_PROMPT = 2;   // level complete prompt
    public static final int TONE_ALERT = 3;    // blocked route alert
    public static final int TONE_BEEP2 = 4;    // turn feedback
    public static final int TONE_BREAK = 5;    // heavy feedback tone

    private final ToneGenerator toneGen;

    public SoundManager(Context context) {
        // Use the music stream for consistency with game audio settings.
        this.toneGen = new ToneGenerator(AudioManager.STREAM_MUSIC, ToneGenerator.MAX_VOLUME);
    }

    /**
     * Play a tone for a given duration (milliseconds). The duration is capped to a reasonable range.
     * @param tone one of the TONE_* constants defined above
     * @param ms   duration in milliseconds (will be clamped between 30 and 500)
     */
    public void playTone(int tone, int ms) {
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
            default:
                toneType = ToneGenerator.TONE_PROP_ACK;
        }
        toneGen.startTone(toneType, duration);
    }
}
