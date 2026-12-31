package com.iz.labirent;

import android.content.Context;
import android.media.MediaPlayer;

/**
 * Plays the bundled background songs as one continuous playlist.
 */
public class MusicManager {
    private static final int[] PLAYLIST = {
            R.raw.bg_music_1,
            R.raw.bg_music_2,
            R.raw.bg_music_3,
            R.raw.bg_music_4,
            R.raw.bg_music_5
    };

    private final Context context;
    private MediaPlayer player;
    private boolean enabled = true;
    private int trackIndex = 0;
    private float volume = 0.80f;

    public MusicManager(Context context) {
        this.context = context.getApplicationContext();
    }

    public void setEnabled(boolean enabled) {
        this.enabled = enabled;
        if (!enabled) stop();
        else start(0);
    }

    public void setVolume(float volume) {
        this.volume = clamp(volume);
        applyVolume();
        if (enabled && this.volume > 0f) start(0);
        if (this.volume <= 0f) stop();
    }

    public void start(int ignoredZone) {
        if (!enabled || volume <= 0f || PLAYLIST.length == 0) return;
        if (player != null) {
            if (!player.isPlaying()) {
                try {
                    player.start();
                } catch (Exception ignored) {
                    resetPlayer();
                    playCurrentTrack();
                }
            }
            return;
        }
        playCurrentTrack();
    }

    public void stop() {
        resetPlayer();
    }

    private void playCurrentTrack() {
        resetPlayer();
        try {
            player = MediaPlayer.create(context, PLAYLIST[trackIndex]);
            if (player == null) return;
            player.setLooping(false);
            applyVolume();
            player.setOnCompletionListener(new MediaPlayer.OnCompletionListener() {
                @Override
                public void onCompletion(MediaPlayer mp) {
                    trackIndex = (trackIndex + 1) % PLAYLIST.length;
                    if (enabled && volume > 0f) playCurrentTrack();
                    else resetPlayer();
                }
            });
            player.start();
        } catch (Exception ignored) {
            resetPlayer();
        }
    }

    private void applyVolume() {
        if (player == null) return;
        try {
            player.setVolume(volume, volume);
        } catch (Exception ignored) {}
    }

    private void resetPlayer() {
        if (player == null) return;
        try {
            player.setOnCompletionListener(null);
            if (player.isPlaying()) player.stop();
        } catch (Exception ignored) {}
        try {
            player.release();
        } catch (Exception ignored) {}
        player = null;
    }

    private static float clamp(float value) {
        if (value < 0f) return 0f;
        if (value > 1f) return 1f;
        return value;
    }
}
