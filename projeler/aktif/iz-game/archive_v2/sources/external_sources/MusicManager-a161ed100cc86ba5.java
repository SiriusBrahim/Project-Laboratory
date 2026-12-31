package com.iz.labirent;

import android.media.AudioFormat;
import android.media.AudioManager;
import android.media.AudioTrack;

/**
 * Procedural music generator for atmospheric drones.
 */
public class MusicManager {
    private AudioTrack audioTrack;
    private Thread musicThread;
    private volatile boolean running = false;
    private float baseFreq = 110f;
    private boolean enabled = true;

    public void setEnabled(boolean enabled) {
        this.enabled = enabled;
        if (!enabled) stop();
    }

    public void start(int zone) {
        if (!enabled) return;
        stop();
        
        // Lower frequencies for deeper zones
        float[] freqs = {110f, 98f, 82.4f, 73.4f, 65.4f, 55f};
        baseFreq = freqs[Math.max(0, Math.min(zone - 1, freqs.length - 1))];
        
        running = true;
        musicThread = new Thread(() -> {
            int sampleRate = 22050;
            int bufferSize = AudioTrack.getMinBufferSize(sampleRate, AudioFormat.CHANNEL_OUT_MONO, AudioFormat.ENCODING_PCM_16BIT);
            audioTrack = new AudioTrack(AudioManager.STREAM_MUSIC, sampleRate, AudioFormat.CHANNEL_OUT_MONO, AudioFormat.ENCODING_PCM_16BIT, bufferSize, AudioTrack.MODE_STREAM);
            
            short[] samples = new short[bufferSize];
            double phase = 0;
            double lfoPhase = 0;
            audioTrack.play();

            while (running) {
                for (int i = 0; i < samples.length; i++) {
                    // Slow volume and frequency modulation for "shimmering" drone effect
                    double lfo = Math.sin(lfoPhase);
                    double currentFreq = baseFreq + (lfo * 2.0);
                    double vol = 0.15 + (lfo * 0.05);
                    
                    samples[i] = (short) (Math.sin(phase) * vol * 32767);
                    phase += 2.0 * Math.PI * currentFreq / sampleRate;
                    lfoPhase += 2.0 * Math.PI * 0.5 / sampleRate; // 0.5Hz modulation
                }
                audioTrack.write(samples, 0, samples.length);
            }
        });
        musicThread.start();
    }

    public void stop() {
        running = false;
        if (musicThread != null) {
            try { musicThread.interrupt(); musicThread.join(500); } catch (InterruptedException ignored) {}
            musicThread = null;
        }
        if (audioTrack != null) {
            try { audioTrack.stop(); audioTrack.release(); } catch (Exception ignored) {}
            audioTrack = null;
        }
    }
}
